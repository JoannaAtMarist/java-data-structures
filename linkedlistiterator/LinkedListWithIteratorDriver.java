package linkedListIterator;

import java.util.Iterator;

import linkedListIterator.interfaces.ListWithIteratorInterface;

/*
 * Chapter 13 Project 1
 * Consider the class LinkedListWithIterator described in Segment 13.9. 
 * Provide a remove operation for the inner class IteratorForLinkedList (see Listing 13-3). 
 * Note you will need another data field.
 */

public class LinkedListWithIteratorDriver {

	public static void main(String[] args) 
	{

		LinkedListWithIterator<String> list = new LinkedListWithIterator<>();
		
		System.out.println("Testing add with Yoda, Han, Obi Wan ");
		list.add("Yoda");
		list.add("Han");
		list.add("Obi Wan");
		displayList(list);
		
		System.out.println("Create an iterator...");
		Iterator<String> iterator = list.iterator();
		System.out.println("Move iterator to next position (2) then remove that entry (Han)");
		iterator.next();
		iterator.remove();
		
		System.out.println("\nList should be: Yoda, Obi Wan");
		displayList(list);
		
	} //end main

	private static void displayList(ListWithIteratorInterface<String> list)
	{		
		Object[] ourArray = list.toArray();
		for (int index = 0; index < ourArray.length; index++)
		{
			System.out.print(ourArray[index] + " \n");
		} // end for
		System.out.println();
	} // end displayList

	
} //end of main
