//
// Copyright (c) 2023 Promineo Tech
// Author:  Promineo Tech Academic Team
// Subject: Arrays & Methods
// Java Week 03 Lab
//
package week03;

public class Week03ArraysAndMethodsLab {

	public static void main(String[] args) {
			
		//
		// Arrays:
		//
		
		// 1. Create an array with the following values 1, 5, 2, 8, 13, 6

		int[] numArray = {1, 5, 2, 8, 13, 6, -4};
		
		// 2. Print out the first element in the array
	
		System.out.println(numArray[0]);
		// 3. Print out the last element in the array without using the number 5
		
		System.out.println(numArray[numArray.length - 1]);
		// 4. Print out the element in the array at position 6, what happens?

		//System.out.println(numArray[6]);
		// 5. Print out the element in the array at position -1, what happens?

			//System.out.println(numArray[-1]);
		// 6. Write a traditional for loop that prints out each element in the array
	
		for (int i = 0; i < 6; i++) {
				System.out.println(numArray[i]);
		}
		// 7. Write an enhanced for loop that prints out each element in the array

		for (int num : numArray) {
			System.out.println(num);
		}
		// 8. Create a new variable called sum, write a loop that adds 
		//			each element in the array to the sum

			double sum = 0;
			for (int x = 0; x < 6; x++) {
				sum += numArray[x];
			}
			System.out.println(sum);
		// 9. Create a new variable called average and assign the average value of the array to it
 
		double average = sum / numArray.length;
		System.out.println(average);
		// 10. Write an enhanced for loop that prints out each number in the array 
		//			only if the number is odd

		for (int num : numArray) {
			if (num % 2 != 0) {
				System.out.println(num);
			}
		}
		// 11. Create an array that contains the values "Sam", "Sally", "Thomas", and "Robert"

		String[] names = {"Sam", "Sally", "Thomas", "Robert"};
		
		// 12. Calculate the sum of all the letters in the new array

		int sumOfNames = 0;
		for (String name : names) {
			sumOfNames += name.length();
			System.out.println(sumOfNames);
		}

		//
		// Methods:
		//
		
		// 13. Write and test a method that takes a String name and prints out a greeting. 
		//			This method returns nothing.
		
		greet("tom");
		
		// 14. Write and test a method that takes a String name and  
		//			returns a greeting.  Do not print in the method.

		
		System.out.println(greeting("bobby"));
		// Compare method 13 and method 14:  
		//		a. Analyze the difference between these two methods.
		//		b. What do you find? 
		//		c. How are they different?
		
		
		// 15. Write and test a method that takes a String and an int and 
		//			returns true if the number of letters in the string is greater than the int
		
		System.out.println(charAmount("Charmander", 5));
		// 16. Write and test a method that takes an array of string and a string and 
		//			returns true if the string passed in exists in the array
		
		System.out.println(wordFind(names, "Sally"));
		// 17. Write and test a method that takes an array of int and 
		//			returns the smallest number in the array
	
		System.out.println(smallestNumber(numArray));
		// 18. Write and test a method that takes an array of double and 
		//			returns the average
		double[] dList = {13.4, 15, 3, 6.8};
		
		System.out.println(average(dList));

		// 19. Write and test a method that takes an array of Strings and 
		//			returns an array of int where each element
		//			matches the length of the string at that position

		int [] results = strLength(names);
			for (int val : results) {
				System.out.println(val);
			}
		// 20. Write and test a method that takes an array of strings and 
		//			returns true if the sum of letters for all strings with an even amount of letters
		//			is greater than the sum of those with an odd amount of letters.

			System.out.println(posOrNeg(names));
		// 21. Write and test a method that takes a string and 
		//			returns true if the string is a palindrome

		System.out.println(isPalindrome("bfghhgfb"));
		
	}
	

	
	// Method 13:

	public static void greet(String name) {
		System.out.println("Welcome " + name + "!" );
	}
	// Method 14:

	public static String greeting(String name) {
		return "Hello " + name + "!";
	}
	
	// Method 15:

	public static boolean charAmount(String word, int num) {
		return(word.length() > num); 
		
		
	}
	// Method 16:

	public static boolean wordFind(String[] array , String word) {
		for (String str : array) {
			if (str.equals(word)) {
				return true;
			}
		}
		return false;
	}
	// Method 17:

	public static int smallestNumber(int[] values) {
		int smallest = values[0];
		for (int number : values) {
			if (number < smallest) {
				smallest = number;
			}  
				
		}
		return smallest;
	}
	// Method 18:

	public static double average(double[] dArray) {
		double dsum = 0;
		for (double dnum : dArray) {
			dsum += dnum;
		}
		return dsum / dArray.length;
		
	}
	// Method 19:

	public static int[] strLength(String[] posLength) {
		int[] results = new int[posLength.length];
		for (int i = 0; i < posLength.length; i++ ) {
			results[i] = posLength[i].length();			
		}
		return results;
	}
	// Method 20:
	
	public static boolean posOrNeg(String[] list) {
		int evens = 0;
		int odds = 0;
		for (String item : list) {
			if (item.length() % 2 == 0) {
				evens += item.length();
			} else {
				odds += item.length();
			}
		}
		return (evens > odds);
	}
	// Method 21:
	
	public static boolean isPalindrome(String string) {
		for (int i = 0; i < string.length() / 2; i++) {
			if (string.charAt(i) != string.charAt(string.length() - i - 1)) {
				return false;
			}
		}
		return true;
	}


}