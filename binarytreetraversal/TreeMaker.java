package binaryTreeTraversal;

import binaryTreeTraversal.interfaces.BinaryTreeInterface;

/*
 * Chp 24 Project 3
 * New assignment: Make all changes necessary to this code to reverse the tree 
 * (resulting in reverse alphabetical order being pulled from the inorder traversal).
 */

/**
   A class that creates a balanced, and possibly full, binary tree
   from an array of Comparable objects.

   @author Charles Hoot
   @author Joseph Erickson
   @author Frank M. Carrano
   @version 5.0
 */
public class TreeMaker<T extends Comparable<? super T>> 
{
	private BinaryTreeInterface<T> tree;	// The most recently formed tree

	public TreeMaker() 
	{
		tree = new BinaryTree<>();
	} // end default constructor
	
	/** Creates and returns a balanced, and possibly full, binary tree
		from an array of Comparable objects.
		@param entries  An array of Comparable objects.
		@param first    Index of the first array entry considered.
		@param last     Index of the last array entry considered.
		@return  A full binary tree of the given data. */
	public BinaryTreeInterface<T> formTree(T[] entries, int first, int last)
	{
		SortArray.selectionSort(entries, last - first + 1);	// Sorts the array
		tree = privateFormTree(entries, first, last);		   // Forms the tree
		return tree;
	} // end formTree

	// Recursively creates a balanced, and possibly full, binary tree
	// from a given array of sorted data.
	private BinaryTreeInterface<T> privateFormTree(T[] entries, int first, int last)
	{
		BinaryTreeInterface<T> root = null;
		
		if (last >= first)
		{
			// Find the middle, rounding up
			int mid = (int)Math.ceil((first + last) / 2.0);
			
			// Recursively create our left and right subtrees
			BinaryTreeInterface<T> left = privateFormTree(entries, first, mid - 1);
			BinaryTreeInterface<T> right = privateFormTree(entries, mid + 1, last);
			
			// Combine both subtrees with our root to make the full tree
			root = new BinaryTree<T>(entries[mid],
					(BinaryTree<T>)left, (BinaryTree<T>)right);
		} // end if
		
		return root;	// Returns either a balanced tree, or null
	} // end privateFormTree

	// Performs an inorder traversal of the entire tree for the last tree formed.
	public void inOrderTraversal() 
	{
		if (tree != null)
			((BinaryTree<T>) tree).iterativeInorderTraverse();
		System.out.println();
	} // end inOrderTraversal


	public void inOrderTraversalReversal() 
	{
		if (tree != null)
			((BinaryTree<T>) tree).iterativeInorderTraverseReverse();
		System.out.println();
	} // end inOrderTraversal
	
	// Performs a preorder traversal of the entire tree for the last tree formed.
	public void preOrderTraversal() 
	{
		if (tree != null)
			((BinaryTree<T>) tree).iterativePreorderTraverse();
		System.out.println();
	} // end preOrderTraversal
	
	
	
} // end TreeMaker

