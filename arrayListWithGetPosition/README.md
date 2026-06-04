# Chapter 11 Project — AList with Array Constructor and getPosition()

This project implements a generic array-based list (`AList`) as described in the textbook. It includes additional functionality for constructing a list from an array and finding the position of an element.

## Files Included
- `ListInterface.java` — Interface defining list behavior
- `AList.java` — Array-based list implementation
- `AListDriver.java` — Test program to verify all methods

## Features
- Add, remove, and retrieve list elements
- Constructor that builds a list from an array
- Method `getPosition(T anEntry)` that returns the position of a given object
- Robust test driver covering normal and edge cases

## How to Run

From the repository root:

```bash
javac -d out arrayListWithGetPosition/*.java
java -cp out arrayListWithGetPosition.AListDriver
```

---

## Attribution

Some base files and interface definitions are based on the textbook:

> _Data Structures and Abstractions with Java_ by Frank M. Carrano & Timothy Henry  
> Interfaces are provided here for academic purposes.

---