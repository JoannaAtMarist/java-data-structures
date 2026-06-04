# LinkedBagWithIterator – Chapter 13 Project 4b

Implements an inner class iterator with `remove()` functionality for a linked-node-based bag structure. Completed for Chapter 13 Project 4b from *Data Structures and Abstractions with Java* by Carrano & Henry.

---

## Assignment Description

> **Project 4b**  
> Implement an iterator that includes a `remove()` operation as an inner class of a linked-node `Bag`.  
> Include the interface definition, class implementing the interface, and a test program.

---

## File Structure

linkedbagiterator/  
LinkedBagWithIterator.java  
LinkedBagWithIteratorDriver.java  
interfaces/  
BagInterface.java  
BagWithIteratorInterface.java   


---

## Features

- Bag uses singly linked nodes internally
- Iterator properly removes the most recent element returned by `next()`
- Supports both head and middle-node removal with pointer updates

---

## Sample Behavior

Bag contents:  
Cookie, Cake, Pie

After iterator `remove()` on the first entry returned by `next()`:  
Cake, Pie

---

## Attribution

Some base files and interface definitions are based on the textbook:

> _Data Structures and Abstractions with Java_ by Frank M. Carrano & Timothy Henry  
> Interfaces are provided here for academic purposes.

---