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

The [demo](Run.java) publishes the same fixture stories before and after unsubscribing two followers. Follow these three deliveries across the separator.

| Story publisher | First batch | After unsubscribe |
| --- | --- | --- |
| Barcelona club channel | Follower `a` receives its club stories | Follower `a` stops receiving them |
| Barcelona players channel | Follower `b` receives the Messi story | Follower `b` still receives it |
| PSG players channel | Follower `b` receives the Neymar story | Follower `b` stops receiving it |

A club's players channel owns its subscriber list. In the [club-objects exercise](../observer-club-news/), the subscriber list instead belongs to each observable player, so the caller can unsubscribe from a single player.

![A notification excerpt from separate club and player channels.](sample.png)
