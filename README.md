# 🚀 Fault Tolerance in Microservices using Spring Boot + Resilience4j

This project demonstrates how to build **resilient microservices** using:

- Spring Boot
- OpenFeign
- Resilience4j
- Eureka (Service Discovery)
- Spring Cloud LoadBalancer

---

# 📌 Implemented Patterns

## 🔁 Retry
Retries failed requests automatically.

## ⚡ Circuit Breaker
Stops calls to failing services and prevents cascading failures.

## ⏱️ TimeLimiter (Timeout)
Limits execution time for slow services.

## 🧱 Bulkhead
Isolates resources (thread pools) to prevent system overload.

## 🚦 Rate Limiter
Controls traffic and limits number of requests.

## 💾 Caching
Stores responses to reduce repeated API calls.

## ⚖️ Load Balancing
Distributes requests across multiple service instances.

---

# 🧩 Project Structure


Resilient-application/
├── Retry-Mechanism/
├── circuit-breaker-mechanism/
├── Timeout-Mechanism/
├── Bulkhead-mechanism/
├── RateLimiter-mechanism/
├── Load-Balance/


Each module is an independent Spring Boot application.

---

# 🏗️ Architecture

Client Service → Feign Client → External Service  
                     ↓  
     Resilience4j (Retry / CB / Timeout / Bulkhead / RateLimiter)

---

# 🛠 Tech Stack

- Java 21
- Spring Boot 3
- Spring Cloud
- OpenFeign
- Resilience4j
- Maven

---


# 🧠 Key Learnings

- AOP is required for Resilience4j annotations
- Feign is blocking → requires Bulkhead for TimeLimiter
- Circuit Breaker prevents cascading failures
- Bulkhead protects system under load
- Service name must match in Eureka & Feign

---
