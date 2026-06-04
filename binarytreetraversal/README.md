# Chapter 24 – Binary Tree Traversal and Reversal

This folder contains the complete solution for **Project 3** from Chapter 24 of _Data Structures and Abstractions with Java_ by Carrano & Henry. The goal is to construct a **balanced binary tree** from a sorted array and demonstrate **inorder traversal in both ascending and descending order**.

---

## Assignment Description

> **Project 3**  
> Construct a binary tree from a sorted array and demonstrate inorder traversal in both normal and reversed orders.  
> You must include all support classes (`BinaryNode`, `BinaryTree`, `TreeMaker`, `LinkedStack`, `LinkedQueue`, etc.) and implement traversal methods without recursion.

---

## Tree Structure

- Built recursively by splitting a **sorted** array at its midpoint (`TreeMaker.formTree`).
- The driver uses fifteen names; `SortArray.selectionSort` orders them before the tree is formed.
- Balanced so inorder traversal visits entries in sorted order.

---

## Features

- Generic implementation: works with any `Comparable` type.
- Traversal Methods Implemented:
  - `iterativeInorderTraverse()` — left → root → right
  - `iterativeInorderTraverseReverse()` — right → root → left 
  - `iterativePreorderTraverse()`
  - `getLevelOrderIterator()` (level-order traversal via iterator)
- Data Structures:
  - `LinkedStack<T>` for depth-based traversals
  - `LinkedQueue<T>` for breadth-first traversal
- Exception handling via:
  - `EmptyTreeException`
  - `EmptyQueueException`

---

## File Structure

`binarytreetraversal/`  
- `BinaryTree.java`, `BinaryNode.java`, `TreeMaker.java`, `Driver.java`  
- `LinkedStack.java`, `LinkedQueue.java`, `SortArray.java`  
- `EmptyTreeException.java`, `EmptyQueueException.java`  
- `interfaces/` — textbook ADT interfaces  


---

## Sample Output (Driver.java)
  
The inorder traversal is:
Anne Bill Bob Erica Jessica Jill Joe John Mark Mary Mike Nancy Paul Susie Tom

The inorder traversal reversed is:
Tom Susie Paul Nancy Mike Mary Mark John Joe Jill Jessica Erica Bob Bill Anne  
 

---

## Attribution

This code was built using textbook scaffolding and interface definitions from:

> _Data Structures and Abstractions with Java_ by Frank M. Carrano & Timothy M. Henry  
> Interfaces are included here solely for educational and academic use.

---

