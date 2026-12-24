# Service request manager

Manage standard and priority requests from a console menu. The program uses a FIFO queue, a priority queue, a deque and a stack of operations.

## Run locally

Use JDK 25 and PowerShell from the repository root.

```powershell
javac -encoding UTF-8 -d out src/Assignment_02/*.java
java -cp out Assignment_02.Main
```

## Try it

Add two regular requests, then process one. Verify that the first request leaves the queue first. Add a priority request and inspect the separate priority queue.
