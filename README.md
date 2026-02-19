![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen)
![Redis](https://img.shields.io/badge/Redis-Distributed%20Cache-red)
![Maven](https://img.shields.io/badge/Maven-Build-blue)
![Docker](https://img.shields.io/badge/Docker-Containerization-2496ED)
![REST API](https://img.shields.io/badge/API-REST-orange)
![License](https://img.shields.io/badge/License-MIT-blue)


# 🚀 Distributed Rate Limiter System

A production-style **Distributed Rate Limiting System** built using **Java, Spring Boot, and Redis**, implementing multiple rate limiting algorithms to control API traffic across distributed server instances.

---

## 📌 Overview

This project demonstrates how modern backend systems protect APIs from abuse, traffic spikes, and denial-of-service scenarios using scalable rate limiting techniques.

The system uses **Redis as a centralized datastore** to maintain request state, enabling consistent rate limiting across multiple application instances.

---

## ✨ Features

✅ Distributed rate limiting using Redis  
✅ Sliding Window Log algorithm implementation  
✅ Token Bucket and Leaky Bucket strategies  
✅ Thread-safe concurrent request handling  
✅ HTTP 429 response handling (Too Many Requests)  
✅ Automatic expiration & memory optimization using Redis TTL  
✅ Clean layered Spring Boot architecture  
✅ Strategy Pattern for pluggable rate limiting algorithms

---

## 🏗️ System Architecture
```
Client Request
↓
Spring Boot Controller
↓
RateLimiterService
↓
RateLimiter Interface (Strategy Pattern)
↓
SlidingWindowLimiter
↓
Redis Sorted Set (ZSET)
↓
Allow / Reject Request
```

---

## ⚙️ Tech Stack

- **Java 17**
- **Spring Boot**
- **Redis**
- **Maven**
- **Docker**
- **REST APIs**

---

## 🧠 Implemented Algorithms

### 1️⃣ Sliding Window Log (Primary)
- Stores request timestamps in Redis Sorted Sets
- Removes expired entries dynamically
- Provides accurate request counting

### 2️⃣ Token Bucket
- Allows burst traffic handling
- Smooth rate control

### 3️⃣ Leaky Bucket
- Ensures steady request processing rate

---

## 🚀 Getting Started

### Prerequisites

- Java 17+
- Maven
- Docker Desktop
- Redis

---

### 1️⃣ Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/distributed-rate-limiter.git
cd distributed-rate-limiter
```
2️⃣ Start Redis (Docker)
```
docker run -d --name redis-server -p 6379:6379 redis
```
3️⃣ Run Application
```
mvn spring-boot:run
```
Application runs on:
```
http://localhost:8080
```
🧪 API Testing
Request
```
GET /api/resource?userId=1
```
Success Response
```
200 OK
Request Allowed
```
Rate Limit Exceeded
```
429 Too Many Requests
Rate limit exceeded
```
📊 Redis Verification
Open Redis CLI:
```
docker exec -it redis-server redis-cli
```
Check stored requests:
```
keys *
zrange rate:1 0 -1
```
🔐 Why Distributed Rate Limiting?
Traditional in-memory limiters fail in multi-server environments.

Using Redis provides:

Shared state across instances

Horizontal scalability

High performance (sub-millisecond checks)

📈 Future Improvements
Atomic Lua Script implementation (race-condition free)

API Gateway integration

Dynamic rate configuration

Metrics & monitoring dashboard

👨‍💻 Author
Sudeep Kumar S M

Backend Developer | Java | Spring Boot | Distributed Systems

⭐ If you like this project
Give it a star on GitHub!
