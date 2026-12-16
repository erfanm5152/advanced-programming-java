# Banking CLI

Assignment 2 from Advanced Programming at Amirkabir University of Technology.

An in-memory simulation with user registration, account creation, deposits, withdrawals, transfers, and a transaction history.

## Problem and solution

The exercise models how bank users open accounts and carry out transactions from a menu. A [user](User.java) owns a collection of [accounts](Account.java). Each account stores its balance and [transaction records](Transaction.java). The [banking system](BankingSystem.java) manages the collections and connects the menu choices to those objects. A useful check is to open an account, make a deposit or withdrawal, and compare the displayed balance with the recorded movement.

## Run

Use JDK 16 or later. From this exercise directory in PowerShell:

```powershell
..\..\scripts\run-exercise.ps1 -Exercise banking-cli
```

## Try it

Choose `Sign up` to create a demo identity, then `Log in` with it. Choose `Add new account`, enter an opening amount such as `100`, and enter a type such as `checking`. Use `Existing accounts` to select that account and view its balance. The demo resets when the program exits.

The optional `System Admin` menu uses the password in `AP_DEMO_ADMIN_PASSWORD` for the `sysadmin` user. Set that environment variable before running the exercise.

![Creating a checking account for a sample user.](sample.png)
