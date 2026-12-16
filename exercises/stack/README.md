# Stack-Based List Reversal

Assignment 3 from Advanced Programming at Amirkabir University of Technology.

A linked stack reverses the order of integers in a linked list. The program pushes the original list onto the stack, then rebuilds the list by popping the stack.

## Problem and solution

Reverse a sequence using last-in, first-out access. The exercise traverses the input list, pushes each value onto its [linked stack](Stack.java), then pops entries to rebuild the list. The first value popped is the last value read. For `n` entries this takes linear work and a stack of up to `n` nodes.

## Run

Use JDK 16 or later. From this exercise directory in PowerShell:

```powershell
..\..\scripts\run-exercise.ps1 -Exercise stack
```

## Try it

Enter one line of integers separated by spaces. For example, `4 8 15 16 23 42` prints the values starting with `42` and ending with `4`.

![A six-value list printed in reverse order.](sample.png)
