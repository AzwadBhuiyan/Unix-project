# Two ways to serve many clients at once in Java

University project from 2023 for Advanced UNIX and Network Programming (CSE 434) at Independent University, Bangladesh. It answers one question: when a server is busy with one client, how does it answer the next one?

| Program | What it does |
|---|---|
| `MultithreadedServer` | Starts a **thread** for each client. Fast to start, and all threads share the same memory. Port 12345 |
| `MultiProcessServer` | Starts a separate **process** (`ClientHandler`) for each client. Slower to start, but a crash in one cannot take down the others. Port 8080 |
| `SimpleClient` | Connects to the threaded server, sends a line and prints the answer |
| `ChainingFilterStreamsExample` | Writes a compressed file by stacking Java streams: file, buffer, gzip |
| `MyGUI` | A first Swing window |

## Try it

You need Java 11 or later.

```bash
javac *.java
java MultithreadedServer        # leave it running
java SimpleClient               # in a second terminal
```

For the process version, start `java MultiProcessServer` and connect with `nc localhost 8080`. Open two terminals: both get answers at the same time.

## Fixed in December 2026

- `MultiProcessServer` did not compile (a missing semicolon), and it waited for the first client to leave before it accepted the second. It now serves them side by side.
- Two files defined a class with the same name, so the project could not be compiled in one go.
- Compiled files are no longer stored in the repo.
