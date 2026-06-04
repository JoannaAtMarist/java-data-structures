package recursiveStackSort;

import java.util.Arrays;

/*
 * Chapter 9 Project 2
 * Project 2: Consider the following algorithm to sort the entries in a stack S1. 
 * First create two empty stacks, S2 and S3. 
 * At any given time, stack S2 will hold the entries in sorted order, with the smallest at the top of the stack. Move the top entry of S1 to S2 by using the following procedure:. Pop and consider the top entry t of S1. Pop entries of stack S2 and push them onto stack S3, until you reach the correct place to put t. Then push t onto S2. Next move all the entries from S3 to S2. 
 * Write a recursive implementation of this algorithm.
 */

public class C9Project2driver {

	public static void main(String[] args) {

		ArrayStackRecursive<String> s1 = new ArrayStackRecursive<>();

		s1.push("Pepsi");
		s1.push("Snapple");
		s1.push("Coke");
		s1.push("Root Beer");
		s1.push("Orange Soda");
		s1.push("7-Up");

		System.out.println("Before sort:");
		System.out.println(Arrays.toString(s1.toArray()));

		s1.sortStack();

		System.out.println("After sort:");
		System.out.println(Arrays.toString(s1.toArray()));

	}

}
