package arraylistIterator;

/*
 * Chapter 13 Project 8
 * Revise the class ArrayListWithIterator outlined in Segment 13.14 so that it extends the class AList, 
 * as discussed in Chapter 11.
 */

import java.util.Iterator;

public class ArrayListWithIteratorEDriver {

	public static void main(String[] args) {

		ArrayListWithIterator<String> list = new ArrayListWithIterator<>();
	
		//add stuff
		list.add("John");
		list.add("Paul");
		list.add("George");
		list.add("Ringo");
		System.out.println("The list: ");
		displayList(list);
		
		System.out.println("The list length: " + list.getLength());
		System.out.println("\nAdd a Yoko: ");
		list.add("Yoko Ono");
		displayList(list);
		
		System.out.println("Iterate to remove a Yoko: ");
		Iterator<String> iterator = list.iterator();
		while (iterator.hasNext()) {
			String entry = iterator.next();
			if (entry.equals("Yoko Ono"))
			{
				iterator.remove();
			}
		}
		displayList(list);
		
	} //end of main

	
	private static void displayList(ArrayListWithIterator<String> list)
	{		
		Iterator<String> iterator = list.iterator();
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		System.out.println();
	} // end displayList
			
} //end of class
