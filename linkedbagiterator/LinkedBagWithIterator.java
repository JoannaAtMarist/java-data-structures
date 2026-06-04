package linkedBagIterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

import linkedBagIterator.interfaces.BagWithIteratorInterface;

/*
 * Chapter 13
 * Project 4b: Implement an iterator that includes 
 * a remove operation as an inner class of a class of bags whose implementation is linked nodes.
 */

/**
A class of bags whose entries are stored in a chain of linked nodes.
The bag is never full.

 */
public final class LinkedBagWithIterator<T> implements BagWithIteratorInterface<T> 
{
	private Node firstNode;       // Reference to first node
	private int numberOfEntries;
	
	/** Adds a new entry to this bag.
    @param newEntry  The object to be added as a new entry
    @return  True if the addition is successful, or false if not. */
	@Override
	public boolean add(T newEntry)  	      // OutOfMemoryError possible
	{
		// add to the beginning of the chain
		Node newNode = new Node(newEntry);
		newNode.next = firstNode; //links new entry to previous entry
		firstNode = newNode;
		numberOfEntries++;

		return true;
	} // end add

	/** Retrieves all entries that are in this bag.
    @return  A newly allocated array of all the entries in this bag. */
	@Override
	public T[] toArray()
	{
		@SuppressWarnings("unchecked")
		T[] result = (T[]) new Object [numberOfEntries];
		int index = 0;
		Node currentNode = firstNode;
		while ((index < numberOfEntries) && (currentNode != null))
		{
			result[index] = currentNode.getData();
			index++;
			currentNode = currentNode.getNextNode();
		}

		return result;
	} // end toArray

	/** Sees whether this bag is empty.
	@return  True if this bag is empty, or false if not. */
	@Override
	public boolean isEmpty()
	{

		return numberOfEntries == 0; //this returns true or false
	} // end isEmpty

	/** Gets the number of entries currently in this bag.
	@return  The integer number of entries currently in this bag. */
	@Override
	public int getCurrentSize()
	{

		return numberOfEntries;
	} // end getCurrentSize

	/** Removes one unspecified entry from this bag, if possible.
	@return  Either the removed entry, if the removal
	was successful, or null. */
	@Override
	public T remove()
	{
		T result = null;
		if (firstNode != null)
		{
			result = firstNode.getData(); //takes data from first entry in the chain and puts it into what we return
			firstNode = firstNode.getNextNode(); //replace first node
			numberOfEntries--;
		}

		return result;
	} // end remove

	/** Removes one occurrence of a given entry from this bag, if possible.
	@param anEntry  The entry to be removed.
	@return  True if the removal was successful, or false otherwise. */
	@Override
	public boolean remove(T anEntry)
	{
		boolean result = false;
		Node nodeN = getReferenceTo(anEntry);
		if (nodeN != null)
		{
			nodeN.setData(firstNode.getData()); //moves the data
			firstNode = firstNode.getNextNode(); //changes the first node
			numberOfEntries--;
			result = true;
		}

		return result;
	} // end remove

	/** Removes all entries from this bag. */
	@Override
	public void clear()
	{
		while (numberOfEntries > 0)
			remove();
	} // end clear

	/** Counts the number of times a given entry appears in this bag.
	 @param anEntry  The entry to be counted.
	 @return  The number of times anEntry appears in this bag. */
	@Override
	public int getFrequencyOf(T anEntry) 
	{
		int frequency = 0;
		int counter = 0;
		Node currentNode = firstNode;
		while ((counter < numberOfEntries) && (currentNode != null))
		{
			if (anEntry.equals(currentNode.getData()))
				frequency++;
			counter++;
			currentNode = currentNode.getNextNode();
		}

		return frequency;
	} // end getFrequencyOf

	/** Tests whether this bag contains a given entry.
	 @param anEntry  The entry to locate.
	 @return  True if the bag contains anEntry, or false otherwise. */
	@Override
	public boolean contains(T anEntry)
	{
		boolean found = false;
		Node currentNode = firstNode;
		while (!found && (currentNode != null))
		{
			if(anEntry.equals(currentNode.getData()))
				found = true;
			else
				currentNode = currentNode.getNextNode();
		}

		return found;
	} // end contains

	// Locates a given entry within this bag.
	// Returns a reference to the node containing the entry, if located,
	// or null otherwise.
	private Node getReferenceTo(T anEntry)
	{
		boolean found = false;
		Node currentNode = firstNode;
		while (!found && (currentNode != null))
		{
			if (anEntry.equals(currentNode.getData()))
				found = true;
			else
				currentNode = currentNode.getNextNode();
		}

		return currentNode;
	} // end getReferenceTo

	
	public Iterator<T> iterator()
	{
		return new IteratorForLinkedBag();
	} // end iterator

	public Iterator<T> getIterator()
	{
		return iterator();
	} // end getIterator
	
	private class IteratorForLinkedBag implements Iterator<T>
	{
		private Node nextNode;
		private Node priorNode;

		private IteratorForLinkedBag()
		{
			nextNode = firstNode;
		} // end default constructor

		@Override
		public boolean hasNext()
		{
			return nextNode != null;
		} // end hasNext

		@Override
		public T next()
		{
			T result;
			if (hasNext())
			{
				result = nextNode.getData();
				nextNode = nextNode.getNextNode(); // Advance iterator
			}
			else
				throw new NoSuchElementException("Illegal call to next(); " +
						"iterator is after end of list.");
			return result; // Return next entry in iteration
		} // end next

		@Override
		public void remove()
		{
			if (priorNode == null)
			{
				firstNode = firstNode.next;
				nextNode = firstNode;
				return;
			}
			priorNode.next = nextNode.next;
			nextNode = priorNode.next;
		} // end remove

	} // end IteratorForLinkedList
	
	
	private class Node
	{
		private T    data; // Entry in bag
		private Node next; // Link to next node

		private Node(T dataPortion)
		{
			this(dataPortion, null);	
		} // end constructor

		private Node(T dataPortion, Node nextNode)
		{
			data = dataPortion;
			next = nextNode;	
		} // end constructor

		private T getData()
		{
			return data;
		} // end getData

		private void setData(T newData)
		{
			data = newData;
		} // end setData

		private Node getNextNode()
		{
			return next;
		} // end getNextNode

		private void setNextNode(Node nextNode)
		{
			next = nextNode;
		} // end setNextNode
	} // end Node


}
