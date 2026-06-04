# BinarySearchTreeWithDuplicates – Chapter 26 Project 1

This project implements a binary search tree (BST) that **allows duplicate entries**. Duplicates are always inserted into the **right subtree**. The tree supports entry lookup, full duplicate retrieval, and standard search tree operations.

Completed for Chapter 26 Project 1 in *Data Structures and Abstractions with Java* by Carrano & Henry.

---

## Assignment Description

> **Project 1**  
> Implement a class of binary search trees where duplicate entries are allowed.  
> - Duplicates must be inserted into the entry’s right subtree.  
> - Implement three core methods:
>   - `add()` (duplicates go in the right subtree)
>   - `getEntry()` (first match)
>   - `getAllEntriesEqualTo()` (all matches)

---

## Features

- Supports recursive `add()` with duplicate handling
- Returns the **first match** with `getEntry()`
- Returns **all matches** with `getAllEntriesEqualTo()`
- Includes a test `Driver.java` that demonstrates correct output

---

## File Structure

`bstwithduplicates/`  
- `BinarySearchTreeWithDuplicates.java` — main BST implementation  
- `Driver.java` — test driver  
- `BinaryTree.java`, `BinaryNode.java`, `LinkedStack.java`, `EmptyTreeException.java`  
- `interfaces/` — textbook ADT interfaces  

---

## Sample Output

`Driver.java` builds a tree from names including duplicates (`Brent`, `Luke`, `Tom`, and others), then exercises `getEntry`, `getAllEntriesEqualTo`, `contains`, `remove`, and `clear`. See the driver source for the full expected trace.


---

## Package

- Core classes: `bstWithDuplicates`
- Interfaces: `bstWithDuplicates.interfaces`

---

## Attribution

This project is adapted from Chapter 26, Segment 26.4 in  
*Data Structures and Abstractions with Java* by Frank M. Carrano & Timothy Henry.

All interface files are included for academic use.

---
