# Store Inventory and Basket

Assignment 3 from Advanced Programming at Amirkabir University of Technology.

A console shop with a predefined catalog, stock counts, a shopping basket, and a running basket total.

## Problem and solution

Keep a catalog, stock quantities and a basket consistent while the customer adds or removes items. [Inventory](Inventory.java) maps products to available stock. [Basket](Basket.java) stores the selected products and derives their total from prices. The [console runner](Main.java) moves one item between those two collections on each add or remove command. Check the basket and stock together to see the effect of returning an item.

## Run

Use JDK 16 or later. From this exercise directory in PowerShell:

```powershell
..\..\scripts\run-exercise.ps1 -Exercise store-inventory
```

## Try it

Use `products` to list stock and `add 1` to add the first listed product to the basket. Use `cart` to see the basket total, `remove 1` to return the first basket item to stock, and `checkout` to finish. Product and basket numbers refer to their respective lists.

![The basket and its recalculated total after removing one item.](sample.png)
