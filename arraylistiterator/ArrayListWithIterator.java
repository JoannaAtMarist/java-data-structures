package arraylistIterator;

/*
 * Chapter 13 Project 8
 * Revise the class ArrayListWithIterator outlined in Segment 13.14 so that it extends the class AList, 
 * as discussed in Chapter 11.
 */

import java.util.Iterator;
import java.util.NoSuchElementException;

import arraylistIterator.interfaces.AList;
import arraylistIterator.interfaces.ListWithIteratorInterface;
/**
   A class that implements the ADT list by using a resizable array and 
   gives it an iterator. 

   @author Frank M. Carrano
   @author Timothy M. Henry
   @version 5.0
 */
public class ArrayListWithIterator<T> extends AList<T> implements ListWithIteratorInterface<T>
{
	private boolean integrityOK = false;

	public ArrayListWithIterator()
	{
		super();
	} // end default constructor

	public ArrayListWithIterator(int initialCapacity)
	{
		super(initialCapacity);
		integrityOK = true;
	} // end constructor


	
	@Override
	public Iterator<T> iterator()
	{
		return new IteratorForArrayList();
	} // end iterator

	@Override
	public Iterator<T> getIterator()
	{
		return iterator();
	} // end getIterator

	
	private class IteratorForArrayList implements Iterator<T>
	{
		private int     nextIndex;     // Index of next entry in the iteration
		private boolean wasNextCalled; // Needed by remove

		private IteratorForArrayList()
		{
			nextIndex = 1;         // Iteration begins at list's first entry
			wasNextCalled = false;
		} // end default constructor

		@Override
		public boolean hasNext()
		{
			return nextIndex <= getLength();
		} // end hasNext

		@Override
		public T next()
		{
			if (hasNext())
			{
				wasNextCalled = true;
				T nextEntry = getEntry(nextIndex);  //use method from ALIST here?
				nextIndex++; // Advance iterator
				return nextEntry;
			}
			else
				throw new NoSuchElementException("Illegal call to next(); " +
						"iterator is after end of list.");
		} // end next

		public void remove()
		{
			if (wasNextCalled)
			{
				// nextIndex was incremented by the call to next, so it is
				// 1 larger than the position number of the entry to be removed
				ArrayListWithIterator.this.remove(nextIndex - 1);
				nextIndex--;               // Index of next entry in iteration
				wasNextCalled = false;     // Reset flag
			}
			else
				throw new IllegalStateException("Illegal call to remove(); " +
						"next() was not called.");
		} // end remove 


	} // end IteratorForArrayList
} // end ArrayListWithIterator

