package recursiveStackSort;

import java.util.Arrays;
import java.util.EmptyStackException;

/*
 * Chapter 9 Project 2
 * Project 2: Consider the following algorithm to sort the entries in a stack S1. 
 * First create two empty stacks, S2 and S3. 
 * At any given time, stack S2 will hold the entries in sorted order, with the smallest at the top of the stack. Move the top entry of S1 to S2 by using the following procedure:. Pop and consider the top entry t of S1. Pop entries of stack S2 and push them onto stack S3, until you reach the correct place to put t. Then push t onto S2. Next move all the entries from S3 to S2. 
 * Write a recursive implementation of this algorithm.
 */

public final class ArrayStackRecursive<T extends Comparable<? super T>> implements StackInterface<T>

{
	private T[] stack; // Array of stack entries
	private int topIndex; // Index of top entry
	private boolean integrityOK = false;
	private static final int DEFAULT_CAPACITY = 50;
	private static final int MAX_CAPACITY = 10000;

	public ArrayStackRecursive() {
		this(DEFAULT_CAPACITY);
	} // end default constructor

	public ArrayStackRecursive(int initialCapacity) {
		integrityOK = false;
		checkCapacity(initialCapacity);

		// The cast is safe because the new array contains null entries
		@SuppressWarnings("unchecked")
		T[] tempStack = (T[]) new Comparable[initialCapacity];
		stack = tempStack;
		topIndex = -1;
		integrityOK = true;
	} // end constructor

	/**
	 * Adds a new entry to the top of this stack.
	 * 
	 * @param newEntry An object to be added to the stack.
	 */
	@Override
	public void push(T newEntry) {
		checkIntegrity();
		ensureCapacity();
		stack[topIndex + 1] = newEntry;
		topIndex++;
	} // end push

	/**
	 * Removes and returns this stack's top entry.
	 * 
	 * @return The object at the top of the stack.
	 * @throws EmptyStackException if the stack is empty before the operation.
	 */
	@Override
	public T pop() {
		checkIntegrity();
		if (isEmpty())
			throw new EmptyStackException();
		else {
			T top = stack[topIndex];
			stack[topIndex] = null;
			topIndex--;
			return top;
		} // end if
	} // end pop

	/**
	 * Retrieves this stack's top entry.
	 * 
	 * @return The object at the top of the stack.
	 * @throws EmptyStackException if the stack is empty.
	 */
	@Override
	public T peek() {
		checkIntegrity();
		if (isEmpty())
			throw new EmptyStackException();
		else
			return stack[topIndex];
	} // end peek

	/**
	 * Detects whether this stack is empty.
	 * 
	 * @return True if the stack is empty.
	 */
	@Override
	public boolean isEmpty() {
		return topIndex < 0;
	} // end isEmpty

	/** Removes all entries from this stack. */
	/** Removes all entries from this queue. */
	@Override
	public void clear() {
		while (isEmpty() == false)
			pop();
	} // end clear

	/**
	 * Retrieves all entries that are in this stack.
	 * 
	 * @return A newly allocated array of all the entries in this stack.
	 */
	@Override
	public T[] toArray() {
		checkIntegrity();

		@SuppressWarnings("unchecked")
		T[] result = (T[]) new Comparable[topIndex + 1]; // OK because T extends Comparable
		for (int i = 0; i <= topIndex; i++) {
			result[i] = stack[i];
		}
		return result;

	} // end toArray

	/**
	 * Throws an exception if this object is not initialized.
	 */
	private void checkIntegrity() {
		if (!integrityOK)
			throw new SecurityException("Object is corrupt.");
	} // end checkIntegrity

	/**
	 * Throws an exception if the client requests a capacity that is too large.
	 * 
	 * @param capacity
	 */
	private void checkCapacity(int capacity) {
		if (capacity > MAX_CAPACITY)
			throw new IllegalStateException("Attempt to create an object whose capacity exceeds " +
					"allowed maximum of " + MAX_CAPACITY);
	} // end checkCapacity

	private void ensureCapacity() {
		if (topIndex >= stack.length - 1) // If array is full, double its size
		{
			int newLength = 2 * stack.length;
			checkCapacity(newLength);
			stack = Arrays.copyOf(stack, newLength);
		} // end if
	} // end ensureCapacity

	/**
	 * Recursively sorts entries from s1 into s2, using s3 as a temporary stack.
	 */
	private void sortStackRecursive(ArrayStackRecursive<T> source,
			ArrayStackRecursive<T> sorted,
			ArrayStackRecursive<T> temp) {

		// if stack is empty or item is greater than top
		if (this.isEmpty())
			return;

		// Pop top of s1
		T t = source.pop();

		// Recursively sort remaining stack
		sortStackRecursive(source, sorted, temp);

		// Move from s2 to s3 until correct spot for t is found
		while (!sorted.isEmpty() && sorted.peek().compareTo(t) < 0) {
			temp.push(sorted.pop());
		}

		// Insert t into sorted stack
		sorted.push(t);

		// Move everything back from s3 to s2
		while (!temp.isEmpty()) {
			sorted.push(temp.pop());
		}

	}

	public void sortStack() {
		ArrayStackRecursive<T> temp = new ArrayStackRecursive<>();
		sortStackRecursive(this, temp, new ArrayStackRecursive<>());

		// Move sorted items back into original stack
		while (!temp.isEmpty()) {
			this.push(temp.pop());
		}
	}

} // end ArrayStack