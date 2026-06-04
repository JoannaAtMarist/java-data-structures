# SortedArrayList – Chapter 17 Project 3

This folder contains the completed source code for **Project 3** from Chapter 17 of _Data Structures and Abstractions with Java_ by Carrano & Henry. The goal is to implement the **Sorted List ADT** using an array-based structure that grows as needed.

---

##  Contents

The following files are included:

SortedArrayList.java ← Full implementation  
SortedArrayListDriver.java ← Test and demonstration  
interfaces/   
AList.java ← Base resizable array list class  
ListInterface.java ← Supporting interface  
SortedListInterface.java ← Interface provided by textbook  



---

##  Assignment Description

**Project 3**  
> Implement the ADT sorted list by using an array to contain the ADT’s entries. Use array resizing so that the sorted list can grow as large as necessary. You must provide all interface, full class implementation, and driver java files.

---

## Features

- Uses generics: `SortedArrayList<T extends Comparable<? super T>>`
- Dynamically resizes the underlying array as needed
- Adds entries in sorted order (increasing)
- Implements full `SortedListInterface` including:
  - `add`, `remove`, `contains`, `getEntry`, `getPosition`, `clear`, `isEmpty`, `getLength`

---

## Driver Behavior

Test adds three strings:  
Buffy, Angel, Spike  
Expected sorted order:  
Angel, Buffy, Spike  
Also includes optional commented tests for:
- `getPosition()`
- `clear()`

---

## Attribution

Some base files and interface definitions are based on the textbook:

> _Data Structures and Abstractions with Java_ by Frank M. Carrano & Timothy Henry  
> Interfaces and utility classes (`SortedListInterface`, `ListInterface`, `AList`) are provided here for academic purposes.

---

