# Chapter 9 Project 2 — Recursive Stack Sort  

Completed for Chapter 9 Project 2 from *Data Structures and Abstractions with Java* by Carrano & Henry.


## Overview

This project implements a recursive algorithm to sort the elements of a stack using two helper stacks. The sorted stack places the smallest element at the top. The class is fully generic, using `T extends Comparable<? super T>`.

---

## Algorithm Summary

1. Use stack `S1` as the input.
2. Use helper stacks `S2` (sorted) and `S3` (temporary).
3. Recursively move elements from `S1` to `S2`, inserting each into its sorted position.
4. Rebuild the sorted result back into `S1`.

---

## Files Included

- `ArrayStackRecursive.java` — Custom generic stack class and sorting logic
- `StackInterface.java` — Interface defining basic stack operations
- `C9Project2driver.java` — Driver program to test sorting with string entries

---

## How to Compile and Run

From the repository root:

```bash
javac -d out recursiveStackSort/*.java
java -cp out recursiveStackSort.C9Project2driver
```

The driver sorts a stack of beverage names (`7-Up`, `Orange Soda`, `Root Beer`, `Coke`, `Snapple`, `Pepsi`) so the smallest entry ends on top.
  
  ---

## Attribution

Some base files and interface definitions are based on the textbook:

> _Data Structures and Abstractions with Java_ by Frank M. Carrano & Timothy Henry  
> Interfaces are provided here for academic purposes.

---
