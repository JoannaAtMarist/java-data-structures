package sortedArrayList;

import java.util.Arrays;

import sortedArrayList.interfaces.SortedListInterface;

/*
 * Chapter 17 Project 3: 
 * Implement the ADT sorted list by using an array to contain the ADT’s entries. 
 * Use array resizing so that the sorted list can grow as large as necessary
 */


public class SortedArrayList<T extends Comparable<? super T>> 
implements SortedListInterface<T>{

	private T[] list;   // Array of list entries; ignore list[0]
	private int numberOfEntries;
	private boolean integrityOK;
	private static final int DEFAULT_CAPACITY = 25;
	private static final int MAX_CAPACITY = 10000;

	public SortedArrayList()
	{
		this(DEFAULT_CAPACITY);
	} // end default constructor

	public SortedArrayList(int initialCapacity)
	{
		integrityOK = false;

		// Is initialCapacity too small?
		if (initialCapacity < DEFAULT_CAPACITY)
			initialCapacity = DEFAULT_CAPACITY;
		else // Is initialCapacity too big?
			checkCapacity(initialCapacity);

		// The cast is safe because the new array contains null entries
		@SuppressWarnings("unchecked")
		T[] tempList = (T[]) new Comparable[initialCapacity];
		list = tempList;
		numberOfEntries = 0;
		integrityOK = true;
	} // end constructor

	
    public void add(T newEntry) {
        if (numberOfEntries == list.length) {
            resize();
        }
        int i = numberOfEntries - 1;
        while (i >= 0 && newEntry.compareTo(list[i]) < 0) {
            list[i + 1] = list[i];
            i--;
        }
        list[i + 1] = newEntry;
        numberOfEntries++;
    }

	public boolean remove(T anEntry)
	{
		boolean result = false;
		int position = getPosition(anEntry);
		if (position > 0)
		{
			removeGap(position);
			result = true;
			numberOfEntries--;
		} //end if
		return result;
	} //end remove

	public int getPosition(T anEntry)
	{
		int position = 1;
		// Find position of anEntry
		while ( (position <= numberOfEntries) &&
				(anEntry.compareTo(list[position-1]) > 0) )
		{
			position++;
		} // end while
		// See whether anEntry is in list
		if ( (position > numberOfEntries) ||
				(anEntry.compareTo(list[position-1]) != 0) )
		{
			position = -position; // anEntry is not in list
		} // end if
		return position;
	} // end getPosition

	public T getEntry(int givenPosition)
	{
		checkIntegrity();
		if ((givenPosition >= 1) && (givenPosition <= numberOfEntries))
		{
			return list[givenPosition - 1];
		}
		else
			throw new IndexOutOfBoundsException(
					"Illegal position given to getEntry operation.");
	} // end getEntry


	public boolean contains(T anEntry) 
	{
		checkIntegrity();
		boolean found = false;
		int index = 1;
		while (!found && (index <= numberOfEntries))
		{
			if (anEntry.equals(list[index - 1]))
				found = true;
			index++;
		} // end while
		return found;
	} // end contains


	public T remove(int givenPosition) 
	{
		checkIntegrity();
		if ((givenPosition >= 1) && (givenPosition <= numberOfEntries))
		{
			// Assertion: The list is not empty
			T result = list[givenPosition - 1]; // Get entry to be removed
			// Move subsequent entries towards entry to be removed,
			// unless it is last in list
			if (givenPosition < numberOfEntries)
				removeGap(givenPosition - 1);
			list[numberOfEntries] = null;
			numberOfEntries--;
			return result; // Return reference to removed entry
		}
		else
			throw new IndexOutOfBoundsException(
					"Illegal position given to remove operation.");
	} // end remove


	public void clear() 
	{
		numberOfEntries = 0;
	} // end clear


	public int getLength() 
	{
		return numberOfEntries;
	} // end getLength


	public boolean isEmpty() 
	{
		return numberOfEntries == 0; // Or getLength() == 0
	} // end isEmpty


	public T[] toArray() 
	{
		checkIntegrity();

		@SuppressWarnings("unchecked")
		T[] result = (T[]) new Comparable[numberOfEntries];
		for (int index = 0; index < numberOfEntries; index++)
		{
			result[index] = list[index];
		} // end for

		return result;
	} // end toArray



	// Throws an exception if this object is not initialized.
	private void checkIntegrity()
	{
		if (!integrityOK)
			throw new SecurityException("Object is corrupt.");
	} // end checkIntegrity

	// Throws an exception if the client requests a capacity that is too large.
	private void checkCapacity(int capacity)
	{
		if (capacity > MAX_CAPACITY)
			throw new IllegalStateException("Attempt to create an object whose capacity exceeds " +
					"allowed maximum of " + MAX_CAPACITY);
	} // end checkCapacity

	// Doubles the capacity of the array list if it is full.
	// Precondition: checkIntegrity has been called.
	private void ensureCapacity()
	{
		int capacity = list.length - 1;
		if (numberOfEntries >= capacity)
		{
			int newCapacity = 2 * capacity;
			checkCapacity(newCapacity); // Is capacity too big?
			list = Arrays.copyOf(list, newCapacity + 1);
		} // end if
	} // end ensureCapacity

	// Shifts entries that are beyond the entry to be removed to the
	// next lower position.
	// Precondition: 1 <= givenPosition < numberOfEntries;
	//               numberOfEntries is list's length before removal;
	//               checkIntegrity has been called.
	// @author Frank M. Carrano, Timothy M. Henry
	// @version 5.0
	private void removeGap(int givenPosition)
	{
		int removedIndex = givenPosition;
		for (int index = removedIndex; index < numberOfEntries; index++)
			list[index] = list[index + 1];
	} // end removeGap

	private void makeRoom(int givenPosition)
	{
		for (int x = numberOfEntries - 1; x >= givenPosition; x--)
		{
			list[x + 1] = list[x];
		}
	}  // end makeRoom

    @SuppressWarnings("unchecked")
    private void resize() {
        int oldCapacity = list.length;
        int newCapacity = oldCapacity * 2;
        T[] newList = (T[]) new Comparable[newCapacity];
        System.arraycopy(list, 0, newList, 0, oldCapacity);
        list = newList;
    }
} //end of class