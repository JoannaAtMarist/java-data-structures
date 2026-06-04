# java-data-structures

Fall 2023  

Java implementations of selected projects and exercises from [_Data Structures and Abstractions with Java_](https://www.pearson.com/en-us/subject-catalog/p/data-structures-and-abstractions-with-java/P200000003380) by Frank M. Carrano and Timothy M. Henry. Each top-level folder is a self-contained assignment with interfaces, implementation classes, and a driver.

## Projects

| Folder | Chapter | Topic |
|--------|---------|--------|
| [`recursiveStackSort`](recursiveStackSort/) | 9 | Recursively sort a stack using two helper stacks |
| [`giftRegistryWithOurList`](giftRegistryWithOurList/) | 10 (Project 16) | Gift registry ADT backed by `OurList` |
| [`arrayListWithGetPosition`](arrayListWithGetPosition/) | 11 | Resizable array list with array constructor and `getPosition()` |
| [`linkedListWithTail`](linkedListWithTail/) | 12 | Singly linked list with tail reference |
| [`linkedlistiterator`](linkedlistiterator/) | 13 (Project 1) | Linked list iterator with `remove()` |
| [`linkedbagiterator`](linkedbagiterator/) | 13 (Project 4b) | Linked bag iterator with `remove()` |
| [`arraylistiterator`](arraylistiterator/) | 13 (Project 8) | Array-based list iterator extending `AList` |
| [`sortedarraylist`](sortedarraylist/) | 17 (Project 3) | Sorted list ADT with array resizing |
| [`binarytreetraversal`](binarytreetraversal/) | 24 (Project 3) | Balanced tree from sorted data; iterative traversals |
| [`bstwithduplicates`](bstwithduplicates/) | 26 (Project 1) | BST allowing duplicates in the right subtree |

See each folder’s `README.md` for assignment details, file layout, and sample behavior.

## Requirements

- Java SE 8 or later (`javac`, `java` on your `PATH`)

## Build and run

Sources use Java packages, but directory names do not always match package names (for example, `sortedarraylist/` uses package `sortedArrayList`). Compile from the **repository root** and place class files in an `out/` directory (already gitignored):

```bash
# Example: sorted array list
javac -d out sortedarraylist/SortedArrayList.java \
              sortedarraylist/SortedArrayListDriver.java \
              sortedarraylist/interfaces/*.java
java -cp out sortedArrayList.SortedArrayListDriver
```

Replace the paths and main class for other projects:

| Main class | Compile paths |
|------------|----------------|
| `recursiveStackSort.C9Project2driver` | `recursiveStackSort/*.java` |
| `giftRegistryWithOurList.GiftRegistryDriver` | `giftRegistryWithOurList/*.java` |
| `arrayListWithGetPosition.AListDriver` | `arrayListWithGetPosition/*.java` |
| `linkedListWithTail.LListWithTailDriver` | `linkedListWithTail/*.java` |
| `linkedListIterator.LinkedListWithIteratorDriver` | `linkedlistiterator/*.java` `linkedlistiterator/interfaces/*.java` |
| `linkedBagIterator.LinkedBagWithIteratorDriver` | `linkedbagiterator/*.java` `linkedbagiterator/interfaces/*.java` |
| `arraylistIterator.ArrayListWithIteratorEDriver` | `arraylistiterator/*.java` `arraylistiterator/interfaces/*.java` |
| `sortedArrayList.SortedArrayListDriver` | `sortedarraylist/*.java` `sortedarraylist/interfaces/*.java` |
| `binaryTreeTraversal.Driver` | `binarytreetraversal/*.java` `binarytreetraversal/interfaces/*.java` |
| `bstWithDuplicates.Driver` | `bstwithduplicates/*.java` `bstwithduplicates/interfaces/*.java` |

## Repository layout

```
java-data-structures/
├── README.md                 # This file
├── recursiveStackSort/
├── giftRegistryWithOurList/
├── arrayListWithGetPosition/
├── linkedListWithTail/
├── linkedlistiterator/
├── linkedbagiterator/
├── arraylistiterator/
├── sortedarraylist/
├── binarytreetraversal/
└── bstwithduplicates/
```

## Attribution

Interface definitions and scaffolding follow the Carrano & Henry textbook. Projects are completed for coursework and kept here for reference.
