# ☕ Core & Advanced Java — Interview Preparation

A practical, interview-focused repository for **Java Backend / Spring Boot / Microservices** preparation.

This repository is built around one simple goal:

> **Learn the concept → understand how it works → write the code → practice interview questions → handle real-world scenarios.**

🔗 **Repository:** https://github.com/brijkishor365/core-and-advance-java

---

## 🎯 What is this Repository?

This is a growing collection of:

- Core Java concepts
- Advanced Java concepts
- Java 8/11/17/21 features
- Collections & HashMap internals
- Stream API & Lambda practice
- Multithreading & Concurrency
- CompletableFuture & Virtual Threads
- Spring Framework & Spring Boot
- REST APIs & Validation
- JPA / Hibernate / Transactions
- SQL & Database interview questions
- Microservices architecture
- Apache Kafka
- Redis & Caching
- Spring Security & JWT
- Docker & Kubernetes
- AWS & Cloud deployment
- CI/CD
- Design Patterns & SOLID
- Production troubleshooting
- Coding / DSA problems
- Scenario-based interview questions
- Interview notes and revision material

The repository is intended to be useful both for **learning from scratch** and for **last-minute interview revision**.

---

# 🗺️ Interview Preparation Roadmap

A recommended order for preparing for a Java Backend / Spring Boot interview:

```text
                    ┌─────────────────────┐
                    │      CORE JAVA      │
                    └──────────┬──────────┘
                               ↓
                    ┌─────────────────────┐
                    │ COLLECTIONS & JVM   │
                    └──────────┬──────────┘
                               ↓
                    ┌─────────────────────┐
                    │ STREAMS & LAMBDA     │
                    └──────────┬──────────┘
                               ↓
                    ┌─────────────────────┐
                    │  CODING / DSA        │
                    └──────────┬──────────┘
                               ↓
                    ┌─────────────────────┐
                    │    SPRING BOOT      │
                    └──────────┬──────────┘
                               ↓
              ┌────────────────┴────────────────┐
              ↓                                 ↓
       ┌───────────────┐                 ┌───────────────┐
       │ JPA / SQL / DB│                 │ REST / SECURITY│
       └───────┬───────┘                 └───────┬───────┘
               └────────────────┬────────────────┘
                                ↓
                    ┌─────────────────────┐
                    │   MICROSERVICES     │
                    └──────────┬──────────┘
                               ↓
             ┌─────────────────┼─────────────────┐
             ↓                 ↓                 ↓
        ┌─────────┐       ┌──────────┐      ┌─────────┐
        │  KAFKA  │       │   REDIS  │      │ RESILIENCY│
        └────┬────┘       └──────────┘      └─────────┘
             └────────────────┬────────────────┘
                              ↓
                    ┌─────────────────────┐
                    │ DOCKER + KUBERNETES │
                    └──────────┬──────────┘
                               ↓
                    ┌─────────────────────┐
                    │    AWS / CLOUD      │
                    └──────────┬──────────┘
                               ↓
                    ┌─────────────────────┐
                    │      CI / CD        │
                    └──────────┬──────────┘
                               ↓
                    ┌─────────────────────┐
                    │ PRODUCTION SCENARIOS│
                    └─────────────────────┘
```

---

# 📚 Topics Covered

## 1. Core Java

### Fundamentals
- OOP
- Class & Object
- Abstraction
- Encapsulation
- Inheritance
- Polymorphism
- Interface
- Abstract class
- Constructors
- `static`
- `final`
- `this`
- `super`

### Important Java Concepts
- String / StringBuilder / StringBuffer
- Immutable classes
- Exception handling
- Checked vs unchecked exceptions
- Exception propagation
- Custom exceptions
- `try-catch-finally`
- `throw` vs `throws`
- Optional
- Wrapper classes
- Autoboxing / Unboxing
- `equals()` and `hashCode()`

---

# 2. Java 8 → Java 21

## Java 8
- Functional Interface
- Lambda Expressions
- Method References
- Stream API
- Default Methods
- Static Interface Methods
- Optional
- `java.time`

## Java 11
- HTTP Client
- `String` improvements such as `strip()`
- Local variable syntax in lambda parameters

## Java 17
- Records
- Sealed Classes
- Pattern Matching for `instanceof`
- Pattern Matching for `switch`

## Java 21
- Virtual Threads
- Record Patterns
- Pattern Matching for `switch`
- Sequenced Collections
- Structured Concurrency
- Scoped Values

---

# 3. Collections Framework

Understand both **how to use collections** and **how they work internally**.

### List
- ArrayList
- LinkedList
- Vector

### Set
- HashSet
- LinkedHashSet
- TreeSet

### Map
- HashMap
- LinkedHashMap
- TreeMap
- ConcurrentHashMap

### Queue
- PriorityQueue
- Queue
- Deque
- BlockingQueue

### Interview Topics
- ArrayList vs LinkedList
- HashMap vs Hashtable
- HashMap vs ConcurrentHashMap
- ConcurrentHashMap vs synchronizedMap
- HashMap internal working
- Hash collision
- Load factor
- Fail-fast vs fail-safe
- Comparable vs Comparator
- Stack vs Queue vs Deque
- Why `equals()` and `hashCode()` matter

---

# 4. Stream API & Lambda

One of the most important sections for Java interviews.

### Core Operations
```text
filter
map
flatMap
sorted
distinct
peek
limit
skip
reduce
collect
groupingBy
partitioningBy
counting
mapping
joining
max
min
findFirst
findAny
anyMatch
allMatch
noneMatch
```

### Common Interview Problems
- Find employee by ID
- Find highest salary
- Find Nth highest salary
- Find highest salary per department
- Top N employees per department
- Group employees by department
- Count employees
- Find duplicate elements
- First non-repeating character
- Character frequency
- Word frequency
- Sort objects using Comparator
- Sum of even numbers
- Group strings by length
- Group anagrams
- Merge arrays
- Find max/min object
- Filter + map combinations

### Important Concept

```text
map()
    → transforms one element into one result

flatMap()
    → transforms one element into multiple elements
    → then flattens the result
```

---

# 5. JVM & Memory

Topics to understand for senior-level interviews:

- JVM architecture
- Heap
- Stack
- Metaspace
- Garbage Collection
- Minor GC / Major GC concepts
- Memory leak
- OutOfMemoryError
- StackOverflowError
- Heap Dump
- Thread Dump
- VisualVM
- Eclipse MAT
- JProfiler
- Class loading
- Runtime memory behavior

---

# 6. Multithreading & Concurrency

### Fundamentals
- Thread
- Runnable
- Callable
- ExecutorService
- Executor framework
- Thread Pool
- Future
- CompletableFuture
- AtomicInteger
- Atomic classes
- `volatile`
- `synchronized`
- Locks
- Race condition
- Deadlock
- Starvation
- Thread states
- `join()`

### Important Comparisons
- Runnable vs Callable
- Future vs CompletableFuture
- `volatile` vs AtomicInteger
- synchronized vs Lock
- Platform Thread vs Virtual Thread

---

# 7. CompletableFuture & Async Programming

Practice:

- `supplyAsync()`
- `runAsync()`
- `thenApply()`
- `thenCompose()`
- `thenCombine()`
- `allOf()`
- `anyOf()`
- Exception handling
- Custom Executor
- Parallel service calls
- Combining multiple API/database calls

Typical real-world pattern:

```text
User Service ───────┐
                    │
Order Service ──────┼──→ CompletableFuture.allOf()
                    │
Payment Service ────┘
                         ↓
                  Combined Response
```

---

# 8. Spring Framework

### Spring Core
- IoC
- Dependency Injection
- Bean
- ApplicationContext
- Component Scan
- `@Component`
- `@Service`
- `@Repository`
- `@Controller`
- `@RestController`
- `@Bean`
- `@Configuration`
- `@Autowired`
- `@Qualifier`
- `@Primary`

### Configuration
- `@Value`
- `@ConfigurationProperties`
- `@Profile`
- `@Conditional`

### AOP
- Aspect
- Join Point
- Pointcut
- Advice
- Proxy
- Cross-cutting concerns

---

# 9. Spring Boot Internals

Understand this flow rather than memorizing it:

```text
main()
  ↓
SpringApplication.run()
  ↓
Environment
  ↓
ApplicationContext
  ↓
Component Scan
  ↓
Bean Definitions
  ↓
Bean Creation
  ↓
Dependency Injection
  ↓
Auto Configuration
  ↓
Embedded Server
  ↓
DispatcherServlet
  ↓
Application Ready
```

### HTTP Request Flow

```text
Client
  ↓
Tomcat
  ↓
Servlet Filter Chain
  ↓
DispatcherServlet
  ↓
HandlerMapping
  ↓
Interceptor
  ↓
HandlerAdapter
  ↓
Controller
  ↓
Service
  ↓
Repository
  ↓
Database
```

---

# 10. REST APIs

Prepare:

- GET / POST / PUT / PATCH / DELETE
- `@RequestBody`
- `@PathVariable`
- `@RequestParam`
- `@RequestHeader`
- `@ResponseStatus`
- `ResponseEntity`
- HTTP status codes
- Content negotiation
- JSON
- XML
- Jackson
- ObjectMapper
- Swagger / OpenAPI
- Postman

---

# 11. Validation & Exception Handling

### Validation
- `@Valid`
- `@Validated`
- Validation Groups
- `@NotNull`
- `@NotEmpty`
- `@NotBlank`
- `@Size`
- `@Min`
- `@Max`
- `@Pattern`
- `@Email`
- `@Positive`
- `@Future`
- `@Past`

### Exception Handling
- `@RestControllerAdvice`
- `@ExceptionHandler`
- Custom Exception
- Global Exception Handler
- Exception propagation
- Error response design

---

# 12. JPA / Hibernate

### Entity Mapping
- `@Entity`
- `@Table`
- `@Id`
- `@GeneratedValue`
- `@Column`
- `@Enumerated`
- `@OneToOne`
- `@OneToMany`
- `@ManyToOne`
- `@ManyToMany`
- `@JoinColumn`
- `@JoinTable`
- `@Embedded`
- `@Embeddable`
- `@EmbeddedId`
- `@Transient`
- `@Version`

### Important Concepts
- Lazy Loading
- Eager Loading
- N+1 problem
- Entity relationships
- Cascade
- Orphan Removal
- First-level cache
- Persistence Context
- Dirty Checking
- JPQL
- Native Query
- Projection

---

# 13. Transactions

Must know:

- `@Transactional`
- Transaction boundaries
- Propagation
- Isolation
- Rollback rules
- Checked vs unchecked exception
- `rollbackFor`
- Self invocation
- Proxy-based transaction management

### Propagation

```text
REQUIRED
REQUIRES_NEW
SUPPORTS
MANDATORY
NOT_SUPPORTED
NEVER
NESTED
```

### Concurrency & Transactions
- Optimistic Locking
- Pessimistic Locking
- `@Version`
- Atomic SQL update
- Race conditions
- Distributed locking

---

# 14. SQL & Database

### Fundamentals
- Normalization
- Denormalization
- ACID
- Indexes
- Composite Index
- Composite Key
- Primary Key
- Foreign Key
- Joins
- Transactions
- Isolation Levels
- Deadlocks
- Query Optimization
- `EXPLAIN`
- Connection Pooling

### Frequently Asked SQL Problems
- 2nd highest salary
- 3rd highest salary
- Nth highest salary
- Highest salary per department
- Employee count per department
- Departments with no employees
- Employees without department
- Duplicate records
- Delete duplicate records
- Employees with same salary
- Employees joined in last N days
- Window functions
- `RANK()`
- `DENSE_RANK()`
- `ROW_NUMBER()`
- `GROUP BY`
- `HAVING`

---

# 15. Apache Kafka 🚀

A dedicated Kafka section is especially important for modern Java/Microservices interviews.

## Fundamentals
- Producer
- Consumer
- Broker
- Topic
- Partition
- Consumer Group
- Offset
- Replication
- ISR
- Leader
- Follower
- Rebalancing
- Consumer Lag

## Producer
- `acks=0`
- `acks=1`
- `acks=all`
- Producer retry
- Idempotent Producer
- Message key
- Batching
- Compression
- `linger.ms`
- `batch.size`

## Consumer
- Auto commit
- Manual commit
- Offset management
- Consumer groups
- Partition assignment
- Rebalancing
- Duplicate processing
- Consumer crash
- Consumer lag

## Reliability
- At-most-once
- At-least-once
- Exactly-once
- Idempotency
- DLT / Dead Letter Topic
- Retry
- Error handling

## Advanced
- Kafka Streams
- Kafka Connect
- Kafka Transactions
- Ordering
- Partition strategy
- Throughput tuning
- Cluster design

### Kafka Mental Model

```text
Producer
   ↓
Topic
   ↓
Partitions
   ↓
Consumer Group
   ↓
Consumers
```

### High-Value Kafka Scenarios
- Consumer crashes before committing offset
- Same message is processed twice
- Kafka message appears to be lost
- Consumer lag suddenly increases
- One partition becomes hot
- Producer retries create duplicates
- Consumer processing is slow
- Need to process millions of events
- Need ordering for a business key
- Failed messages need reprocessing

---

# 16. Microservices

### Core Concepts
- Microservices architecture
- Service boundaries
- Database per service
- API Gateway
- Service Discovery
- Configuration Server
- Synchronous communication
- Asynchronous communication
- REST
- Feign Client
- Kafka
- Event-driven architecture

### Patterns
- API Gateway
- Saga
- Outbox
- Circuit Breaker
- Retry
- Fallback
- CQRS
- Event-driven architecture

### Important Scenario
```text
Payment successful
        ↓
Order creation failed
        ↓
How do you maintain consistency?
        ↓
Saga / Compensation / Outbox / Events
```

---

# 17. Spring Security & JWT

Prepare:

- Authentication vs Authorization
- Spring Security filter chain
- UserDetailsService
- AuthenticationManager
- DaoAuthenticationProvider
- PasswordEncoder
- JWT
- Access Token
- Refresh Token
- Stateless authentication
- Role-based authorization
- Method-level security
- CORS
- CSRF
- Session vs JWT

### Typical Flow

```text
Request
  ↓
Security Filter Chain
  ↓
Authentication
  ↓
UserDetailsService
  ↓
PasswordEncoder
  ↓
Authenticated User
  ↓
Authorization
  ↓
Controller
```

---

# 18. Redis & Caching

Prepare:

- Why Redis?
- Cache-aside
- Read-through
- Write-through
- Write-behind
- Cache invalidation
- TTL
- LRU
- LFU
- Distributed lock
- Rate limiting
- Redis for login attempt tracking
- Redis as fallback/cache

---

# 19. Docker 🐳

A backend interview should cover both basic and production-level Docker knowledge.

### Fundamentals
- Image
- Container
- Dockerfile
- Layers
- Volume
- Network
- Environment variables
- Port mapping
- Registry

### Common Commands
```bash
docker build
docker run
docker ps
docker stop
docker start
docker restart
docker rm
docker rmi
docker logs
docker exec
docker inspect
```

### Interview Questions
- Image vs container
- Why Docker?
- Dockerfile best practices
- Multi-stage builds
- Container networking
- Port mapping
- Persistent storage
- Environment-specific configuration
- Secrets
- CPU/memory limits
- Container health checks
- Debugging a container that immediately stops

### Spring Boot Deployment

```text
Java Application
      ↓
Maven Build
      ↓
JAR
      ↓
Docker Image
      ↓
Registry / ECR
      ↓
Container
```

---

# 20. Kubernetes ☸️

Important for production-oriented Java/Spring Boot interviews.

## Architecture
- Cluster
- Control Plane
- Worker Node
- API Server
- Scheduler
- Controller Manager
- etcd
- Kubelet
- Container Runtime

## Core Objects
- Pod
- Deployment
- ReplicaSet
- Service
- Ingress
- ConfigMap
- Secret
- Namespace

## Scaling
- Horizontal Pod Autoscaler
- Requests
- Limits
- CPU
- Memory
- Replica scaling

## Health Checks
- Liveness Probe
- Readiness Probe
- Startup Probe

## Deployment
- Rolling update
- Rollback
- Zero-downtime deployment
- Canary deployment

### Useful Commands
```bash
kubectl get pods
kubectl get deployments
kubectl get services
kubectl describe pod <pod>
kubectl logs <pod>
kubectl exec -it <pod> -- /bin/sh
kubectl scale deployment <name> --replicas=3
kubectl rollout status deployment <name>
kubectl rollout history deployment <name>
kubectl rollout undo deployment <name>
```

### Kubernetes Scenarios
- Pod is continuously restarting
- Pod is `CrashLoopBackOff`
- Readiness probe failing
- Liveness probe failing
- Deployment stuck
- Service not reachable
- Traffic is not reaching the pod
- CPU is high but HPA is not scaling
- Memory limit causes OOMKilled
- Need zero-downtime deployment
- Need rollback after a bad release

---

# 21. AWS ☁️

## Compute
- EC2
- Lambda
- ECS
- EKS
- Fargate
- Elastic Beanstalk

## Storage
- S3
- EBS

## Networking
- VPC
- Subnet
- Security Group
- Route 53
- CloudFront
- Load Balancer
- ALB
- API Gateway

## Database
- RDS
- Read Replica
- Multi-AZ

## Security
- IAM User
- IAM Role
- Policies
- Secrets Manager
- KMS

## Monitoring
- CloudWatch
- CloudTrail
- Logs
- Metrics
- Alarms

## Containers
- ECR
- ECS
- Fargate
- EKS

### Typical AWS Architecture

```text
User
 ↓
Route 53
 ↓
CloudFront
 ↓
API Gateway / ALB
 ↓
Microservices
 ↓
Redis
 ↓
RDS
```

### AWS Interview Scenarios
- EC2 CPU is 95% — what will you do?
- Auto Scaling is not launching instances.
- API suddenly becomes slow.
- Lambda is timing out.
- Database connections are exhausted.
- S3 access is denied.
- Need zero-downtime deployment.
- Need high availability across AZs.
- Need to process very high traffic.
- Need to reduce AWS cost.
- Need centralized monitoring.
- Need secret management.

---

# 22. CI/CD

Typical production flow:

```text
Developer
   ↓
Git
   ↓
CI Pipeline
   ↓
Build
   ↓
Unit Tests
   ↓
SonarQube
   ↓
Docker Build
   ↓
Push Image
   ↓
ECR
   ↓
Deploy
   ↓
Health Check
   ↓
Production
```

Tools commonly encountered:

- Jenkins
- GitHub Actions
- Azure DevOps
- Maven
- SonarQube
- Docker
- Amazon ECR
- ECS / EKS

### Interview Topics
- CI vs CD
- Build pipeline
- Deployment pipeline
- Environment promotion
- Approval gates
- Artifact management
- Rollback
- Blue-Green
- Rolling
- Canary
- Zero-downtime deployment

---

# 23. Design Patterns

Focus on patterns frequently used in backend systems:

### Creational
- Singleton
- Factory
- Builder

### Structural
- Adapter

### Behavioral
- Chain of Responsibility
- Observer
- Strategy

### Distributed / Microservice Patterns
- Saga
- Outbox
- Circuit Breaker
- Retry
- API Gateway

---

# 24. SOLID Principles

```text
S → Single Responsibility
O → Open / Closed
L → Liskov Substitution
I → Interface Segregation
D → Dependency Inversion
```

For each principle, learn:

**Definition → Why → Bad Design → Better Design → Real Project Example**

---

# 25. Production & Troubleshooting Scenarios 🔥

This section is extremely important for experienced developers.

## API is slow

Investigate:

```text
Response Time
   ↓
Application Logs
   ↓
Database
   ↓
External APIs
   ↓
Thread Pool
   ↓
CPU / Memory
   ↓
GC
   ↓
Connection Pool
   ↓
Cache
   ↓
Network
   ↓
Recent Deployment
```

## Memory Leak
- Heap dump
- MAT
- VisualVM
- Static collections
- Cache growth
- Unclosed resources

## Deadlock
- Thread dump
- Lock analysis
- Consistent lock ordering

## DB Connection Pool Exhaustion
Check:
- Hikari pool
- Long-running queries
- Connection leaks
- Transaction boundaries

## Kafka Failure
Check:
- Producer logs
- Topic
- Partition
- Offset
- Consumer group
- DLT
- Retention
- Broker health
- Consumer lag

## Microservice Down
Think about:
- Timeout
- Retry
- Circuit breaker
- Fallback
- Cache
- Async processing
- Health checks
- Auto scaling

---

# 26. Scenario-Based Interview Questions

Don't prepare only definition-based questions. Practice explaining what you would **actually do in production**.

### Scenario 1 — API became 10x slower
> An API was taking 2 seconds earlier and now takes 10 seconds. How will you investigate?

### Scenario 2 — Payment succeeded but order failed
> Payment is deducted but order creation fails. How will you maintain consistency?

### Scenario 3 — Duplicate Kafka message
> Consumer processed the same business event twice. How will you prevent duplicate business impact?

### Scenario 4 — Consumer crashed
> Consumer crashes after processing but before committing the offset. What happens?

### Scenario 5 — Kafka lag increasing
> Consumer lag keeps increasing in production. What will you check?

### Scenario 6 — Database connection pool exhausted
> Application suddenly reports that it cannot obtain a JDBC connection. What will you investigate?

### Scenario 7 — Memory leak
> JVM memory keeps increasing and eventually the application crashes. How will you troubleshoot it?

### Scenario 8 — Multiple instances execute the same scheduler
> Three application instances are running the same scheduled job. How will you ensure only one executes it?

### Scenario 9 — Downstream service unavailable
> Service C is down but Service A should continue serving the user. What will you design?

### Scenario 10 — High traffic
> Your API receives 100,000+ requests per minute. How will you scale it?

### Scenario 11 — Kubernetes pod keeps restarting
> Pod enters `CrashLoopBackOff`. What is your troubleshooting approach?

### Scenario 12 — Auto Scaling not working
> CPU is 95% but no additional instances/pods are created. What will you verify?

### Scenario 13 — Production deployment failure
> A new deployment causes 500 errors. How will you rollback and investigate?

### Scenario 14 — DB and Kafka inconsistency
> Database transaction succeeds but Kafka event is not published. How will you solve it?

### Scenario 15 — Brute-force login
> A user keeps entering the wrong password repeatedly. How will you protect the API?

---

# 27. Coding Practice

## Easy
- Reverse string
- Palindrome
- Prime number
- Factorial
- Fibonacci
- Character frequency
- First non-repeating character
- Duplicate elements
- Remove duplicates
- String compression

## Medium
- Anagram grouping
- Top K frequent elements
- Longest substring
- Two Sum
- Merge intervals
- Sliding window
- Longest 0/1 balanced subarray
- Best Time to Buy and Sell Stock
- Largest number
- Subarray sum

## Stream Practice
- Employee problems
- Grouping
- Sorting
- Filtering
- Mapping
- Reducing
- Top N
- Department-wise problems
- Nested collections
- `flatMap()`

---

# 28. Recommended Interview Answer Framework

For an experienced Java/Spring developer, don't stop at a definition.

Use this structure:

```text
1. What is it?
2. Why do we use it?
3. How does it work internally?
4. Real-world example
5. Advantages
6. Disadvantages / trade-offs
7. Alternatives
8. Common pitfalls
9. Production scenario
```

### Example

Instead of saying:

> "Kafka is a messaging system."

A stronger interview answer explains:

```text
What → Distributed event streaming platform

Why → Asynchronous communication, buffering, scalability

How → Producer → Topic → Partition → Consumer Group

Internals → Offset, replication, ISR, leader/follower

Trade-offs → Ordering is partition-level, duplicates can happen

Production → Retry, idempotency, DLT, monitoring, lag
```

---

# 29. How to Use This Repository

### Beginner
Start with:

```text
Core Java
↓
Collections
↓
Streams
↓
OOP
↓
Exception Handling
↓
Multithreading
```

### Backend Developer
Then move to:

```text
Spring Boot
↓
REST
↓
JPA
↓
SQL
↓
Security
↓
Microservices
```

### Production / Senior Preparation

Then:

```text
Kafka
↓
Redis
↓
Docker
↓
Kubernetes
↓
AWS
↓
CI/CD
↓
System Design
↓
Production Scenarios
```

### Final Revision

Before an interview:

```text
Coding
+
Stream Questions
+
HashMap / Collections
+
Spring Boot Internals
+
SQL
+
Kafka
+
Microservices
+
AWS
+
Docker/Kubernetes
+
Scenario-Based Questions
```

---

# 30. Contribution & Growth

This repository is intentionally kept as a **living interview-preparation notebook**.

Topics, code examples, questions, scenarios and notes can continue to grow over time.

The focus is not just memorizing answers, but building enough understanding to:

- Explain concepts clearly
- Write code without relying on memorized snippets
- Understand internals
- Compare alternatives
- Debug real production issues
- Design scalable systems
- Handle scenario-based interviews

---

# ⭐ Goal

> **Don't prepare just to answer interview questions. Prepare until you can explain, code, debug, and design.**

Happy learning and all the best for the interviews! 🚀☕
