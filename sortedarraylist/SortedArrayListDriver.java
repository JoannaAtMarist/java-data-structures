package sortedArrayList;

import sortedArrayList.interfaces.SortedListInterface;

public class SortedArrayListDriver {

public static void main(String[] args) {

		//create the list from the array
		SortedListInterface<String> list = new SortedArrayList<>();
		
		//Test add
		list.add("Buffy");
		System.out.println("Testing add Buffy: ");
		printList(list);
		list.add("Angel");
		System.out.println("Testing add Angel: ");
		printList(list);
		list.add("Spike");
		System.out.println("Testing add Spike: ");
		printList(list);
		


	} //end of main

	
	public static void printList(SortedListInterface<String> list)
	{
		Object[] ourArray = list.toArray();
		int numberOfEntries = list.getLength();
		for (int index = 0; index < numberOfEntries; index++)
		{
			System.out.print(list.getEntry(index+1) + " \n");
		} // end for
		System.out.println();
		
	} //end of printList
	
} //end of class


