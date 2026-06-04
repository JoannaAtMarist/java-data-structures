package linkedBagIterator;

/*
 * Chapter 13
 * Project 4b: Implement an iterator that includes 
 * a remove operation as an inner class of a class of bags whose implementation is linked nodes.
 */

import java.util.Iterator;

import linkedBagIterator.interfaces.BagWithIteratorInterface;

public class LinkedBagWithIteratorDriver {
	
	public static void main(String[] args) 
	{

		LinkedBagWithIterator<String> bag = new LinkedBagWithIterator<>();
		
		System.out.println("Testing add with Cookie, Cake, Pie ");
		bag.add("Cookie");
		bag.add("Cake");
		bag.add("Pie");
		displayBag(bag);
		
		System.out.println("Create an iterator...");
		Iterator<String> iterator = bag.iterator();
		System.out.println("Move iterator to next position then remove that entry");
		iterator.next();
		iterator.remove();
		
		displayBag(bag);
		
	} //end main

	private static void displayBag(BagWithIteratorInterface<String> bag)
	{		
		Object[] ourArray = bag.toArray();
		for (int index = 0; index < ourArray.length; index++)
		{
			System.out.print(ourArray[index] + " \n");
		} // end for
		System.out.println();
	} 
	

} //end of main

