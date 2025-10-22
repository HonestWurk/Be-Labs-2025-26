//
// Copyright (c) 2023 Promineo Tech
// Author:  Promineo Tech Academic Team
// Subject:  StringBuilders, Lists, Sets, & Maps
// Java Week 04 Lab  
//
package week4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Week04StringBuilderListSetMapLab {

	public static void main(String[] args) {

		// 1. Why would we use a StringBuilder instead of a String?
		// 		a. Instantiate a new StringBuilder
		//		b. Append the characters 0 through 9 to it separated by dashes
		// 				Note:  make sure no dash appears at the end of the StringBuilder
		
		StringBuilder numbers = new StringBuilder();
		for (int i = 0; i < 10; i++) {
			if (i < 9) {
				numbers.append(i + "-");
			}else {
				numbers.append(i);
			}
			
		}
		System.out.println(numbers.toString());
		// 2. List of String:
		//		a. Create a list of Strings 
		//		b. Add 5 Strings to it, each with a different length

		List<String> str = new ArrayList<String>();
		
		str.add("Poseidon");
		str.add("Hephaestus");
		str.add("Hades");
		str.add("Apollo");
		str.add("Zeus");
		
		// 3. Write and test a method that takes a list of strings 
		//			and returns the shortest string

		System.out.println(shortestString(str));
		// 4. Write and test a method that takes a list of strings 
		//			and returns the list with the first and last element switched

		System.out.println(swapFirstLast(str));
		// 5. Write and test a method that takes a list of strings 
		//			and returns a string with all the list elements concatenated to each other,
		// 			separated by a comma

		System.out.println(concatAll(str));
		// 6. Write and test a method that takes a list of strings and a string 
		//			and returns a new list with all strings from the original list
		// 			containing the second string parameter (i.e. like a search method)

		System.out.println(findString(str, "e"));
		// 7. Write and test a method that takes a list of integers 
		//			and returns a List<List<Integer>> with the following conditions specified
		//			for the return value:
		//		a. The first List in the returned value contains any number from the input list 
		//			that is divisible by 2
		//		b. The second List contains values from the input list that are divisible by 3
		//		c. The third containing values divisible by 5, and 
		//		d. The fourth all numbers from the input List not divisible by 2, 3, or 5

		List<Integer> values = new ArrayList<Integer>();
		values.add(2);
		values.add(3);
		values.add(5);
		values.add(11);
		
		System.out.println(numberTime(values));
		// 8. Write and test a method that takes a list of strings 
		//			and returns a list of integers that contains the length of each string

		System.out.println(howManyLetters(str));
		
		// 9. Create a set of strings and add 5 values

		Set<String> names = new HashSet<String>();
		names.add("Braden");
		names.add("Flannery");
		names.add("Gabriel");
		names.add("Sam");
		names.add("David");
		
		// 10. Write and test a method that takes a set of strings and a character 
		//			and returns a set of strings consisting of all the strings in the
		// 			input set that start with the character parameter.

		System.out.println(startsWith(names, 'B'));
		
		// 11. Write and test a method that takes a set of strings 
		//			and returns a list of the same strings
	
		System.out.println(sameStuff(names));

		// 12. Write and test a method that takes a set of integers 
		//			and returns a new set of integers containing only even numbers 
		//			from the original set

		Set<Integer> numbas = new HashSet<Integer>();
		numbas.add(3);
		numbas.add(45);
		numbas.add(13);
		numbas.add(44);
		numbas.add(456);
		
		System.out.println(isEven(numbas));
		// 13. Create a map of string and string and add 3 items to it where the key of each
		// 			is a word and the value is the definition of the word

		Map<String, String> dictionary = new HashMap<String, String>();
		dictionary.put("Start", "begin or be reckoned from a particular point in time or space.");
		dictionary.put("End", "a final part of something, especially a period of time, an activity, or a story.");
		dictionary.put("Middle", "the point or position at an equal distance from the sides, edges, or ends of something.");
		
		
		// 14. Write and test a method that takes a Map<String, String> and a string 
		// 			and returns the value for a key in the map that matches the
		// 			string parameter (i.e. like a language dictionary lookup)

		System.out.println(lookup(dictionary, "End"));
		// 15. Write and test a method that takes a List<String> 
		//			and returns a Map<Character, Integer> containing a count of 
		//			all the strings that start with a given character
		
		System.out.println(howManyStartWith(str));
	}
	
	
	// Method 15:
	
	public static Map<Character, Integer> howManyStartWith(List<String> list){
		Map<Character, Integer> results = new HashMap<Character, Integer>();
		for (String str : list) {
			char c = str.charAt(0);
			if(results.get(c) == null) {
				results.put(c, 1);
			} else {
				results.put(c, results.get(c) + 1);
			}
		}
		return results;
	}
	
	// Method 14:
	
	public static String lookup(Map<String, String> list, String search){
		String result = list.get(search);
		return result;
	}
	
	// Method 12:
	
	public static Set<Integer> isEven(Set<Integer> list){
		Set<Integer> results = new HashSet<Integer>();
		for (int number : list) {
			if (number % 2 == 0) {
				results.add(number);
			}
		}
		return results;
	}
	
	// Method 11:
	
	public static Set<String> sameStuff(Set<String> list){
		Set<String> results = new HashSet<String>();
		for (String string : list) {
			results.add(string);
		}
		return results;
	}

	// Method 10:
	
	public static Set<String> startsWith(Set<String> list, char x){
		Set<String> results = new HashSet<String>();
		for (String string : list) {
			if (string.charAt(0) == x) {
				results.add(string);
			}
		}
		return results;
	}
	
	// Method 8:
	
	public static List<Integer> howManyLetters(List<String> list){
		List<Integer> results = new ArrayList<Integer>();
		for (String string : list) {
			results.add(string.length());
		}
		return results;
	}
	
	// Method 7:
	
	public static List<List<Integer>> numberTime(List<Integer> list) {
		List<List<Integer>> results = new ArrayList<List<Integer>>();
		List<Integer> divisibleBy2 = new ArrayList<Integer>();
		List<Integer> divisibleBy3 = new ArrayList<Integer>();
		List<Integer> divisibleBy5 = new ArrayList<Integer>();
		List<Integer> indivisible = new ArrayList<Integer>();
		
		for (Integer value : list) {
			if (value % 2 == 0) {
				divisibleBy2.add(value);
			} else if (value % 3 == 0) {
				divisibleBy3.add(value);
			} else if (value % 5 ==0) {
				divisibleBy5.add(value);
			} else {
				indivisible.add(value);
			}
		}
		
		results.add(divisibleBy2);
		results.add(divisibleBy3);
		results.add(divisibleBy5);
		results.add(indivisible);
		return results;
	}
	
	// Method 6:
	
	public static String findString(List<String> list, String search) {
		List<String> results = new ArrayList<String>();
		for (String string : list) {
			if (string.contains(search)) {
				results.add(string);
			}
		}
		return results.toString();
	}
	
	// Method 5:
	
	public static String concatAll(List<String> list) {
		String concat = new String();
		for (String string : list) {
			concat += string + ", ";
		}
		return concat.toString();
	}
	
	// Method 4:
	
	public static String swapFirstLast(List<String> list) {
		String first = list.getFirst();
		list.set(0, list.getLast());
		list.set(list.size() - 1, first);
		return list.toString();
	}
	
	// Method 3:
	
	public static String shortestString(List<String> list) {
		String shortest = list.get(0);
		for (String string : list) {
			if (string.length() < shortest.length()) {
				shortest = string;
			} 
				
		}
		return shortest;	
	}	
	

}