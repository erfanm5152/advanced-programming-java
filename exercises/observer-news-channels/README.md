# Observer Pattern with News Channels

Assignment 5 from Advanced Programming at Amirkabir University of Technology.

A second sports-news demo that gives each club separate channels for club updates, players, and matches. Followers subscribe to the channels they want.

## Problem and solution

Let followers subscribe to topics within a club. [Club](Club.java) dispatches general news, player news and match news to distinct [channel objects](Channel.java). Each channel keeps its own subscribers and sends the same kind of news object to its followers. The sample run shows which recipients remain after one or more subscriptions are removed.

## Run

Use JDK 16 or later. From this exercise directory in PowerShell:

```powershell
..\..\scripts\run-exercise.ps1 -Exercise observer-news-channels
```

## Try it

The demo runs from its built-in fixtures. Compare the first batch of recipient lines with the second batch after subscriptions are removed. The [club-objects exercise](../observer-club-news/) models similar notifications using the subjects directly.

![A notification excerpt from separate club and player channels.](sample.png)
