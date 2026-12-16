# Custom Linked List

Assignment 2 from Advanced Programming at Amirkabir University of Technology.

An integer linked list built from nodes. The console runner reads commands, then prints lookup results and the list in order.

## Problem and solution

Maintain an ordered list of integers with operations for insertion at either end, membership, and access to or removal of a middle element. [The list implementation](LinkedList.java) links nodes explicitly. The runner collects commands up to `finish`, then applies them in order. In the example the list becomes `5, 10, 20`, so the middle value is 10 and the membership query for 20 succeeds.

## Run

Use JDK 16 or later. From this exercise directory in PowerShell:

```powershell
..\..\scripts\run-exercise.ps1 -Exercise custom-linked-list
```

## Try it

Type one command per line. Type `finish` to execute the batch. Use `add` and `addFirst` to insert values, `contains` to check membership, and `findMiddle` or `removeMiddle` to work with the middle node.

```text
add 10
add 20
addFirst 5
findMiddle
contains 20
print
finish
```

![Commands and results from adding three values and inspecting the list.](sample.png)
