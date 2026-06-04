package linkedBagIterator.interfaces;

/*
 * Chapter 13
 * Project 4b: Implement an iterator that includes 
 * a remove operation as an inner class of a class of bags whose implementation is linked nodes.
 */

import java.util.Iterator;

/**
An interface for the ADT Bag that has an iterator implementing 
the interface BagIterator.
*/
public interface BagWithIteratorInterface <T> extends BagInterface<T>, Iterable<T>
{
	   public Iterator<T> getIterator();
	} // end ListWithIteratorInterface{

