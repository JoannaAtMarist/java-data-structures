# LinkedListWithIterator – Chapter 13 Project 1

Implements a custom singly linked list with an internal iterator that supports `remove()`. Completed for Chapter 13 Project 1 from *Data Structures and Abstractions with Java* by Carrano & Henry.

---

## Assignment Description

> **Project 1**  
> Add a working `remove()` method to the inner class `IteratorForLinkedList` as described in Segment 13.9.  
> Include the interface definition, implementing class, and a test driver.

---

## File Structure

linkedlistiterator/  
LinkedListWithIterator.java  
LinkedListWithIteratorDriver.java  
interfaces/  
ListInterface.java  
ListWithIteratorInterface.java    


---

## Features

- Custom linked list implementation with internal iterator
- Iterator supports safe `remove()` of most recent item returned by `next()`
- Traversal and modification tested in a sample driver

---

## Sample Behavior

Initial list:  
Yoda, Han, Obi Wan

After iterator `remove()` on the second entry:  
Yoda, Obi Wan


---

## Attribution

Some base files and interface definitions are based on the textbook:

> _Data Structures and Abstractions with Java_ by Frank M. Carrano & Timothy Henry  
> Interfaces are provided here for academic purposes.

---