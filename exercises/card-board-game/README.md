# Card and Board Game

Assignment 4 from Advanced Programming at Amirkabir University of Technology.

A turn-based console card game for three to five local players. It shows each player’s hand size, the direction of play, and the card in the middle. Special cards can change the next turn or the direction.

## Problem and solution

Represent a shared turn-based card game that can combine human and computer-controlled players. [BoardGame](BoardGame.java) holds the cards in circulation. [Game](Game.java) tracks whose turn is next, requests a playable card, and applies the effects exposed by the specialized [Capable](Capable.java) card classes. The example shows the current middle card and the change in hand sizes as turns proceed.

## Run

Use JDK 16 or later. From this exercise directory in PowerShell:

```powershell
..\..\scripts\run-exercise.ps1 -Exercise card-board-game
```

## Try it

Enter a player count between `3` and `5`. Choose `1` to play against bots or `2` for local multiplayer. On a human turn, use the number shown beside a playable card. The terminal uses ANSI colors to distinguish card types.

![Opening turns and colored cards in a three-player game against bots.](sample.png)
