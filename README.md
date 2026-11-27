# Stack Implementation Using Singly Linked List in Java

## Overview
This repository contains a custom implementation of a **Stack** data structure using a **Singly Linked List** in Java, built from scratch without using Java's built-in `Stack` class or Collection Framework (`ArrayList`, `LinkedList`, etc.).

## Features Implemented
- `push(int data)` — Inserts an element at the top of the stack in $O(1)$ time.
- `pop()` — Removes and returns the top element in $O(1)$ time, handling `Stack Underflow` when empty.
- `peek()` — Returns the top element without removing it.
- `isEmpty()` — Checks whether the stack is empty.
- `size()` — Returns the current count of elements in $O(1)$ time.
- `display()` — Prints all elements from top to bottom.

## Additional Challenge Solutions
1. **Reverse a String** using the custom Stack.
2. **Palindrome Check** using the custom Stack.
3. **Reverse a Stack** using an auxiliary Stack.
4. **Find Middle Element** of the Stack using slow and fast pointers on the Linked List.

## How to Run
```bash
javac Node.java Stack.java Main.java
java Main