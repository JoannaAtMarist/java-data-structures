# ArrayListWithIterator – Chapter 13 Project 8

This project extends a resizable array list (`AList`) to support an iterator with a working `remove()` method. Completed for Chapter 13 Project 8 from *Data Structures and Abstractions with Java* by Carrano & Henry.

---

## Assignment Description

> **Project 8**  
> Revise the class `ArrayListWithIterator` to extend the class `AList`, as discussed in Chapter 11.  
> Include interface definition, class implementing the interface, and a test program.

---

## File Structure

arraylistiterator/  
ArrayListWithIterator.java  
ArrayListWithIteratorEDriver.java  
interfaces/  
AList.java  
ListInterface.java  
ListWithIteratorInterface.java    


---

## Features

- Uses an inner class iterator with `hasNext()`, `next()`, and `remove()`
- Extends `AList<T>` and works with generic types
- `remove()` correctly shifts elements and prevents illegal calls

---

## Sample Behavior

Original list:  
John, Paul, George, Ringo

After adding `Yoko Ono` and removing it during iteration, the list is again:  
John, Paul, George, Ringo

---

## Attribution

Some base files and interface definitions are based on the textbook:

> _Data Structures and Abstractions with Java_ by Frank M. Carrano & Timothy Henry  
> Interfaces are provided here for academic purposes.

---
