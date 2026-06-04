# Chapter 10 Project 16 — Gift Registry ADT

This project implements a Gift Registry system using a custom list class (`OurList`) backed by Java’s ArrayList. The GiftRegistry supports ranking and management of desired gifts, as described in the assignment.

## Files Included
- `ListInterface.java` — Interface defining generic list operations
- `OurList.java` — A wrapper over `ArrayList` that implements `ListInterface`
- `GiftRegistry.java` — The main ADT implementation for a gift registry
- `GiftRegistryDriver.java` — A test program that validates all functionality

## GiftRegistry Features
- Add gifts by default or at a specific rank
- Remove or replace a gift at a specific rank
- Search for a gift using `.contains()`
- Convert the registry to an array with `.toArray()`
- Check list length and emptiness

## How to Run

From the repository root:

```bash
javac -d out giftRegistryWithOurList/*.java
java -cp out giftRegistryWithOurList.GiftRegistryDriver
```

---

## Attribution

Some base files and interface definitions are based on the textbook:

> _Data Structures and Abstractions with Java_ by Frank M. Carrano & Timothy Henry  
> Interfaces are provided here for academic purposes.

---