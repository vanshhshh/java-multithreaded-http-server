<div align="center">
<img src="https://raw.githubusercontent.com/vanshhshh/vanshhshh/main/assets/java-multithreaded-http-server.svg" width="70%" alt="HTTP Server"/>
</div>

![Conceptual architecture](docs/portfolio-architecture.svg)

*Request lifecycle and bounded concurrency.*

# Java Multithreaded HTTP Server

A **multithreaded HTTP server built completely from scratch in Java**, using low-level socket programming and core concurrency primitives.  
This project intentionally avoids frameworks (Spring, Netty, Jetty) to demonstrate a **deep understanding of how web servers actually work internally**.

---

## 🚀 Why This Project

Most web projects hide complexity behind frameworks.  
This project focuses on **systems fundamentals** that large product companies (FAANG-level) care about:

- Thread management
- Backpressure and load shedding
- Request lifecycle handling
- Concurrency correctness
- Performance under load
- Clean architecture and separation of concerns

---

## 🧠 Architecture Overview

Client
|
TCP Socket
|
ServerSocket (Accept Loop)
|
ThreadPoolExecutor (Bounded Queue)
|
ClientHandler
|
Router → RouteHandler
|
HttpResponse

yaml
Copy code

### Key Design Principles
- **Bounded thread pool** to prevent memory exhaustion
- **Backpressure** via rejected tasks instead of unbounded queues
- **Stateless request handling** for horizontal scalability
- **Asynchronous logging** to avoid blocking worker threads

---

## ⚙️ Features

- Multithreaded request handling using `ThreadPoolExecutor`
- Bounded request queue with backpressure
- HTTP request parsing (from raw sockets)
- Lightweight routing system
- Thread-safe metrics using atomic variables
- Asynchronous, non-blocking logging
- Graceful connection handling

---

## 🧵 Threading Model

- Thread pool size is derived from available CPU cores
- Avoids one-thread-per-request anti-pattern
- Rejects excess load instead of crashing the server
- Designed to remain stable under high concurrency

---

## 📂 Project Structure

.
├── Main.java
├── server/
│ ├── HttpServer.java
│ ├── ClientHandler.java
│ └── ServerConfig.java
├── http/
│ ├── HttpRequest.java
│ └── HttpResponse.java
├── routing/
│ ├── Router.java
│ └── RouteHandler.java
└── util/
├── Logger.java
└── Metrics.java

yaml
Copy code

---

## ▶️ How to Run

### Compile
```bash
javac -d . Main.java server/*.java http/*.java routing/*.java util/*.java
Run
bash
Copy code
java -cp . Main
Server starts on:

arduino
Copy code
http://localhost:8080
🌐 Available Endpoints
Endpoint	Description
/health	Health check
/hello	Test endpoint
/metrics	Total successful requests

Example:

bash
Copy code
curl http://localhost:8080/health
🧪 Load Testing & Performance
Load tested using Apache Bench:

bash
Copy code
ab -n 1000 -c 50 http://localhost:8080/health
Observations
Server handled concurrent requests without crashing

Excess requests were rejected gracefully (backpressure)

Thread-safe metrics counted only successful requests

No memory leaks or thread explosion observed

This validates correct concurrency and load-shedding behavior.

🔄 Trade-offs & Design Decisions
Blocking I/O chosen for simplicity and clarity

Backpressure preferred over infinite queueing

Minimal HTTP support (focused on core mechanics)

Logging moved off request threads for performance

📌 What This Demonstrates
Understanding of Java concurrency primitives

How real HTTP servers manage load

Thread safety under concurrent access

Clean separation of responsibilities

System-level thinking beyond CRUD applications

🚧 Future Improvements
Non-blocking I/O using Java NIO (Selector)

HTTP keep-alive support

Token-bucket rate limiting

Graceful shutdown hooks

Prometheus-style metrics export

👤 Author
Vansh Sharma
B.Tech Computer Science
