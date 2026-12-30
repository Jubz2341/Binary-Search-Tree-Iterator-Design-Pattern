# Student Record Binary Search Tree

A Java data structures project that stores student records in a binary search tree (BST) and provides three independent traversal strategies through the Iterator design pattern.

## Features

- Stores first name, last name, department and student ID.
- Uses student ID as the tree key.
- Implements the java.util.Iterator interface.
- Supports three traversal orders:

| Traversal | Order |
| --- | --- |
| Preorder | Root → Left → Right |
| Inorder | Left → Root → Right |
| Postorder | Left → Right → Root |

## Key classes

- [StudentRecord](StudentRecord.java): stores student data.
- [TreeNode](TreeNode.java): represents a tree node.
- [BinarySearchTree](BinarySearchTree.java): manages insertion and traversal.
- [Driver](Driver.java): inserts sample records and prints each traversal.

## Build and run

Requires a Java Development Kit (JDK).

```bash
javac *.java
java Driver
```

The driver prints preorder, inorder and postorder traversals of the sample records.

## Design approach

The Iterator pattern separates traversal from the internal tree representation. Inorder traversal of a BST visits its records by ascending key.


## Demo screenshot

Student record insertion and binary search tree traversal output.

![Binary Search Tree Iterator Design Pattern demo output](08-Binary-Search-Tree-Iterator-Design-Pattern%281%29.png)
