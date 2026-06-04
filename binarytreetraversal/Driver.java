package binaryTreeTraversal;

/*
 * Chp 24 Project 3
 * New assignment: Make all changes necessary to this code to reverse the tree 
 * (resulting in reverse alphabetical order being pulled from the inorder traversal).
 */

/** 
   A driver that demonstrates the class TreeMaker.

   @author Charles Hoot
   @author Joseph Erickson
   @version 5.0
 */
public class Driver
{
	public static void main(String[] args) 
	{
		String wordList[] = {"Joe", "Mike", "Jill", "Mark", "Anne", "Susie", "John",
							"Mary", "Paul", "Bob", "Bill", "Jessica", "Nancy", "Tom",
							"Erica"};

		TreeMaker<String> tree = new TreeMaker<>();
		tree.formTree(wordList, 0, wordList.length - 1);

		System.out.println("\nThe inorder traversal is:");
		tree.inOrderTraversal();
		
		System.out.println("\nThe inorder traversal reversed is:");
		tree.inOrderTraversalReversal();
		
	} // end main
}  // end Driver

/*

The inorder traversal is:
Anne Bill Bob Erica Jessica Jill Joe John Mark Mary Mike Nancy Paul Susie Tom 
 */