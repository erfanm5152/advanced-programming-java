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

The [built-in demo](Run.java) republishes the same set of fixture stories after follower `a` removes their subscription to Barcelona and follower `b` removes their subscription to Neymar. The second batch omits those deliveries and still sends the Messi story to follower `b`.

The [player adapter](AdaptedPlayer.java) wraps a `Player` and provides the observable behavior. A call to [`Club.followPlayers`](Club.java) iterates over the club's current adapted players and subscribes a follower to each. The [channel variant](../observer-news-channels/) moves that subscription boundary to the club's players channel.

![A notification excerpt from the built-in club and player fixtures.](sample.png)
