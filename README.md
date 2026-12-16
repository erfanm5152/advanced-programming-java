# Advanced Programming in Java

Seven Java programs from the second-semester Advanced Programming course at Amirkabir University of Technology. The commits follow the order of assignments 2–5. Each exercise builds independently because several use the default package and define their own entry point.

| Assignment | Exercise | What it covers |
| --- | --- | --- |
| 2 | [custom-linked-list](exercises/custom-linked-list/) | A linked list and a console demo |
| 2 | [banking-cli](exercises/banking-cli/) | An in-memory model of users, accounts, and transactions |
| 3 | [stack](exercises/stack/) | A stack backed by linked nodes |
| 3 | [store-inventory](exercises/store-inventory/) | Products, inventory, and a shopping basket |
| 4 | [card-board-game](exercises/card-board-game/) | A card-based board game with local and computer-controlled players |
| 5 | [observer-club-news](exercises/observer-club-news/) | Follower notifications through club and news objects |
| 5 | [observer-news-channels](exercises/observer-news-channels/) | The same broadcasting exercise organized around separate channels |

Each exercise page describes its problem, the classes or data structures that solve it, and an example from the running program. The first two assignments focus on data structures and object responsibilities. The game adds turn-dependent behavior, and the observer exercises model subscription and notification.

## Run an exercise

Use a JDK with `java` and `javac` on your PATH. These commands were tested with JDK 16.

```powershell
.\scripts\run-exercise.ps1 -Exercise observer-news-channels
```

On a Unix-style shell:

```sh
mkdir -p build/observer-news-channels
javac -encoding UTF-8 -d build/observer-news-channels exercises/observer-news-channels/*.java
java -cp build/observer-news-channels Run
```

The store exercise uses `Main`. The other exercises use `Run`. The banking CLI uses in-memory demonstration accounts. Set `AP_DEMO_ADMIN_PASSWORD` in your shell if you want to try the optional `sysadmin` menu.
