# Java-project
# Binary Search Tree – Iterator Design Pattern
This project demonstrates the implementation of the Iterator Design Pattern in Java to traverse a Binary Search Tree (BST) containing student records.
Features
- Stores student records containing first name, last name, department, and student ID.
- Uses student IDs as keys for the Binary Search Tree.
- Implements the java.util.Iterator interface.
- Supports three tree traversal methods:
  - Preorder: Root → Left → Right
  - Inorder: Left → Root → Right
  - Postorder: Left → Right → Root
- Displays student information based on the selected traversal method.
Project Structure
Class	Description
StudentRecord	Represents student information.
TreeNode	Represents an individual tree node.
BinarySearchTree	Manages tree operations and provides iterators.
Iterators	Implement the three traversal methods.
Driver Class	Demonstrates tree insertion and traversal operations.


Design Pattern
Iterator Pattern
The Iterator Design Pattern provides a way to sequentially access elements within a data structure without exposing its internal implementation. This project uses three independent iterators to support different traversal strategies while maintaining encapsulation and modularity.
Technologies and Concepts
- Java
- Object-Oriented Programming (OOP)
- Iterator Design Pattern
- Binary Search Trees
- Data Structures and Algorithms
- Encapsulation
- Java Collections Framework
