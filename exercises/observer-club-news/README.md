# Observer Pattern with Club Objects

Assignment 5 from Advanced Programming at Amirkabir University of Technology.

A sports-news demo in which followers subscribe to club, player, and match objects. The subjects notify their subscribers when the program publishes a story.

## Problem and solution

Help a follower receive sports news from the particular clubs, players or matches they follow. An [observable](Observable.java) keeps its subscriptions and calls each [observer](Observer.java) when a story is published. [Follower](Follower.java) implements the callback and prints the received news. Removing a subscription changes the recipient list for later stories.

```mermaid
flowchart LR
    subject["Club, player or match"] --> publish["Publish a news item"]
    publish --> notify["Notify subscribed observers"]
    notify --> follower["Follower prints the story"]
```

## Run

Use JDK 16 or later. From this exercise directory in PowerShell:

```powershell
..\..\scripts\run-exercise.ps1 -Exercise observer-club-news
```

## Try it

The demo runs from its built-in fixtures. Watch the recipient lines before and after the separator, where the program removes a follower subscription and sends another batch of stories.

![A notification excerpt from the built-in club and player fixtures.](sample.png)
