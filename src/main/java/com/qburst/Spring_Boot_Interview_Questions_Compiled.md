# Spring Boot / Java Interview Questions — Compiled & Expanded

---

# 1. PREPARATION ROADMAP

## Priority 1 — Must Know
1. Core Java
2. Collections + HashMap
3. Java 8 Streams/Lambda
4. Spring Core + Spring Boot internals
5. REST APIs + Validation + Exception Handling
6. JPA/Hibernate + Transactions
7. SQL/Database
8. Kafka
9. Microservices
10. Multithreading + CompletableFuture

## Priority 2 — Strong Interview Advantage
11. Spring Security + JWT
12. AWS
13. Docker
14. Kubernetes
15. Redis / Caching / Rate Limiting
16. Production troubleshooting / Observability
17. Design Patterns + SOLID
18. Java 17 / 21

## Priority 3
19. Reactive/WebFlux
20. Git / CI-CD
21. Miscellaneous / behavioral

---

# 2. SPRING CORE

## 2.1 Spring Internal Working
Source flow:
```text
Start application
  ↓
Prepare Environment
  ↓
Create ApplicationContext
  ↓
Component Scan & Bean Creation
  ↓
Start Embedded Server
  ↓
Post-startup tasks
```

### Interview Questions
- Spring internally kaise kaam karta hai?
- `ApplicationContext` kya hai?
- IoC aur Dependency Injection kya hai?
- Component scan kya karta hai?
- Bean kab create hota hai?
- Auto-configuration kya hai?

## 2.2 `@SpringBootApplication`
Combines:
- `@Configuration`
- `@EnableAutoConfiguration`
- `@ComponentScan`

### Follow-ups
- `@EnableAutoConfiguration` dependency aur configuration ke basis par beans kaise configure karta hai?
- `@ComponentScan` kis package ko scan karta hai?
- Main class package placement galat ho to kya problem hogi?

## 2.3 `@Profile` vs `@Conditional`
- `@Profile` → environment-specific bean/configuration.
- `@Conditional` → custom condition satisfy hone par bean/configuration.

### Source example themes
- dev/prod specific DataSource.
- `app.env=prod` ke basis par conditional bean.

## 2.4 Stereotype Annotations
| Annotation | Role |
|---|---|
| `@Component` | Generic Spring bean |
| `@Service` | Business/service logic |
| `@Repository` | DAO/repository layer + exception translation |
| `@Controller` | MVC controller |
| `@RestController` | REST controller = `@Controller + @ResponseBody` |

## 2.5 Dependency Injection
Important annotations:
- `@Bean`
- `@Autowired`
- `@Qualifier`
- `@Primary`
- `@Value`

### Scenario
**Question:** Same interface ke 2 `@Service` implementations hain aur repository me `@Autowired Iservice service` hai. Kya hoga?

**Answer:** Spring ko multiple candidates milenge; ambiguity resolve karne ke liye `@Qualifier` ya `@Primary` use karte hain.

## 2.6 Bean Scope
- singleton
- prototype
- request
- session
- application
- websocket

## 2.7 Bean Lifecycle
Source:
```text
Constructor / Instantiation
   ↓
Dependency Injection
   ↓
@PostConstruct
   ↓
Bean Ready
   ↓
@PreDestroy
   ↓
Destroyed
```

### Scenario
**Question:** `@PostConstruct` kis stage par execute hota hai?

**Answer:** Dependency injection ke baad, bean ready hone se pehle initialization ke liye.

---

# 3. SPRING MVC / REQUEST FLOW

## 3.1 Simplified Request Cycle
```text
Client
 ↓
HTTP Request
 ↓
Embedded Tomcat
 ↓
DispatcherServlet
 ↓
Handler Mapping
 ↓
Controller
 ↓
Service
 ↓
Repository
 ↓
Database
```

## 3.2 More Accurate Request Cycle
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
HandlerInterceptor
 ↓
HandlerAdapter
 ↓
Controller Method
 ↓
Service
 ↓
Repository
 ↓
DB
```

Response side:
```text
Controller
 ↓
HttpMessageConverter
 ↓
DispatcherServlet
 ↓
Filters
 ↓
Tomcat
 ↓
Client
```

### Scenario
**Question:** API call controller tak kaise pahunchti hai?

**Answer:** Request Tomcat par aati hai, filters/interceptors se pass hoti hai, DispatcherServlet HandlerMapping/HandlerAdapter ke through matching controller method identify karta hai, phir response message converters ke through serialize hota hai.

---

# 4. SPRING WEB / REST

## 4.1 Important Annotations
- `@GetMapping`
- `@PostMapping`
- `@PutMapping`
- `@PatchMapping`
- `@DeleteMapping`
- `@RequestBody`
- `@PathVariable`
- `@RequestParam`
- `@RequestHeader`
- `@ResponseStatus`
- `@RestControllerAdvice`
- `@ExceptionHandler`

## 4.2 `consumes` vs `produces`
- `consumes` → request body ka expected media type.
- `produces` → response media type.

Example theme from source:
```java
@PutMapping(
    value = "/product",
    produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
    consumes = {MediaType.APPLICATION_JSON_VALUE}
)
```

## 4.3 Validation
Source covers:
- `@Valid`
- `@Validated`
- `@Min`, `@Max`
- `@NotNull`, `@NotEmpty`, `@NotBlank`
- `@Size`, `@Pattern`, `@Email`
- `@Positive`, `@PositiveOrZero`
- `@Past`, `@Future`

### `@Valid` vs `@Validated`
- `@Valid` → Bean Validation trigger.
- `@Validated` → Spring-specific extension; validation groups and method validation support.

### Scenario
**Question:** Create aur Update me alag validation rules kaise lagayenge?

**Answer:** Validation groups define karke `@Validated(Create.class)` / `@Validated(Update.class)` use kar sakte hain.

## 4.4 Exception Handling
- Exception propagation
- Custom exception
- Global exception handling
- `@ControllerAdvice` / `@RestControllerAdvice`
- `@ExceptionHandler`

---

# 5. JACKSON / JSON / DTO

Important annotations:
- `@JsonProperty`
- `@JsonIgnore`
- `@JsonFormat`
- `@JsonIgnoreProperties`
- `@JsonCreator`
- `@JsonValue`

Other topics:
- `ObjectMapper`
- DTO mapping
- MapStruct
- Interface projection
- Selected fields ko DTO me copy karna
- JSON ↔ Java object serialization/deserialization

### Scenario
**Question:** JSON me field ka naam `user_name` hai lekin Java field `userName` hai. Kaise map karoge?

**Answer:** Jackson annotation jaise `@JsonProperty` use kar sakte hain, ya global naming strategy configure kar sakte hain.

---

# 6. JPA / HIBERNATE

## 6.1 Core Annotations
- `@Entity`
- `@Table`
- `@Id`
- `@GeneratedValue`
- `@Column`
- `@OneToOne`
- `@OneToMany`
- `@ManyToOne`
- `@ManyToMany`
- `@JoinColumn`
- `@JoinTable`
- `@Enumerated`
- `@Transient`
- `@Version`
- `@Embedded`
- `@Embeddable`
- `@EmbeddedId`

## 6.2 Lazy / Eager / N+1
Questions:
- Lazy loading kya hai?
- Eager loading kya hai?
- N+1 problem kya hai?
- N+1 identify aur resolve kaise karoge?

### Scenario
**Question:** 100 employees fetch kiye, har employee ke department ke liye alag query chal rahi hai. Problem?

**Answer:** N+1 query problem ho sakti hai. Fetch join, entity graph, batch fetching ya query redesign se fix karte hain.

## 6.3 Enum Mapping
- `EnumType.STRING` usually safer readable persistence choice.
- `EnumType.ORDINAL` numeric position store karta hai, enum order change hone par risky ho sakta hai.

## 6.4 Composite Key
Source asks `@Embeddable` + `@EmbeddedId`.

Typical pattern:
```java
@Embeddable
class ProductKey {
    private Long orderId;
    private Long productId;
}

@Entity
class Order {
    @EmbeddedId
    private ProductKey key;
}
```

---

# 7. TRANSACTIONS

## 7.1 `@Transactional`
Questions:
- `@Transactional` kya karta hai?
- Checked exception par rollback hota hai?
- Runtime exception par?
- `rollbackFor` kya karta hai?
- Private method par `@Transactional` ka kya effect?
- Self-invocation me proxy issue?

## 7.2 Propagation
| Propagation | Meaning |
|---|---|
| REQUIRED | Existing transaction join, otherwise create |
| REQUIRES_NEW | Existing suspend karke new transaction |
| MANDATORY | Existing transaction must exist |
| NESTED | Existing transaction ke andar savepoint-style nested behavior |

Also know:
- SUPPORTS
- NOT_SUPPORTED
- NEVER

### Scenario
**Question:** Payment save ho gaya aur uske baad RuntimeException aa gayi. Kya hoga?

**Answer:** Normally transaction rollback trigger hoga, provided operation same transactional proxy/transaction boundary ke andar ho.

### Scenario
**Question:** Checked exception par bhi rollback chahiye.

**Answer:** `@Transactional(rollbackFor = Exception.class)` jaisi configuration use kar sakte hain.

---

# 8. DATABASE / CONNECTION POOL

## 8.1 Database Questions
- Multiple DB connections.
- Connection pooling.
- HikariCP.
- Long-running queries.
- Connection leak.
- DB deadlock.
- Query execution plan.
- Index usage.

## 8.2 Multiple Databases in Spring Boot
Source answer theme:
- Separate `DataSource` beans.
- Separate `EntityManagerFactory`.
- Separate `TransactionManager`.
- Repositories ko corresponding EntityManagerFactory se map karna.

### Scenario
**Question:** One API ko 3 databases se data lana hai. Kaise karoge?

**Answer:** Multiple datasource configurations define karo, each datasource ke liye JPA infrastructure configure karo, aur service layer me appropriate repositories invoke karo. Cross-database atomic transaction chahiye ho to distributed transaction trade-offs carefully evaluate karo.

## 8.3 Connection Pool Exhaustion
Symptom:
```text
Cannot get JDBC Connection
```

Check:
- Hikari pool size.
- Long-running DB operations.
- Connection leaks.
- Slow queries.

Do not blindly increase the pool; first identify why connections are occupied.

---

# 9. JAVA CORE

## 9.1 OOP
- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Interface vs abstract class
- Composition vs inheritance

## 9.2 Java 8
- Functional interface
- Lambda
- Method reference
- Default method
- Static interface method
- Stream API
- Date/Time API
- Metaspace
- HashMap changes
- `map` vs `flatMap`

## 9.3 Method Reference Forms
```text
ClassName::staticMethod
object::instanceMethod
ClassName::instanceMethod
ClassName::new
```

## 9.4 Java 11
- HTTP Client
- `trim()` vs `strip()`

## 9.5 Java 16/17
- Pattern matching for `instanceof`
- Records
- Sealed classes
- Sealed interfaces
- Pattern matching concepts in switch

## 9.6 Java 21
- Virtual Threads
- Pattern Matching for switch
- Record Patterns
- Sequenced Collections
- Structured Concurrency
- Scoped Values

### Virtual Thread Mental Model
```text
Platform Thread → heavier OS-backed execution unit
Virtual Thread  → lightweight JVM-managed thread
Carrier Thread  → platform thread running virtual-thread work
```

### Scenario
**Question:** 10,000 mostly blocking I/O tasks hain. Java 21 me kya consider karoge?

**Answer:** Virtual threads strong candidate hain because they are designed for high-concurrency workloads, particularly I/O-bound work. CPU-bound work automatically faster nahi ho jata.

---

# 10. FUTURE / COMPLETABLEFUTURE / EXECUTOR

## 10.1 Future vs CompletableFuture vs ExecutorService vs Virtual Thread
```text
Future
→ result later

CompletableFuture
→ async result + compose/chain/combine/error handling

ExecutorService
→ task execution mechanism / thread management

Virtual Thread
→ lightweight thread model for high concurrency
```

## 10.2 Parallel Independent Calls
Typical source pattern:
```java
CompletableFuture<User> user = ...;
CompletableFuture<Order> order = ...;
CompletableFuture<Account> account = ...;

CompletableFuture.allOf(user, order, account).join();
```

### Scenario
**Question:** User, Orders aur Payments independently fetch hote hain. Sequential calls me 900 ms lag rahe hain. Kya karoge?

**Answer:** Independent I/O calls ko parallel execute kar sakte ho using `CompletableFuture`, suitable executor, or virtual threads. Then `allOf` / composition se aggregate response build karo.

## 10.3 `@Async`
Source includes `@Async`.

Know:
- Caller immediately return kar sakta hai.
- Thread execution asynchronously hota hai.
- Proper executor configuration important hai.
- Exceptions ko async execution model me correctly handle karna hota hai.

---

# 11. CONCURRENCY / THREADING

## 11.1 Thread States
- RUNNABLE
- BLOCKED
- WAITING
- TIMED_WAITING

## 11.2 `join()`
Question:
- `t3.join()` ka effect?

Answer:
- Current thread waits until `t3` completes before continuing past the join.

## 11.3 volatile vs AtomicInteger
Source distinction:
- `volatile` → visibility, not general atomic compound-operation safety.
- `AtomicInteger` → atomic operations + visibility using atomic/CAS-style mechanisms.

## 11.4 Runnable vs Callable
- Runnable → result return nahi karta; checked exception directly throw nahi karta.
- Callable → result return kar sakta hai; checked exception throw kar sakta hai.

## 11.5 Race Condition
Question:
- Multiple instances / threads same record update kar rahe hain. Kaise prevent karoge?

Candidates:
- Optimistic locking (`@Version`)
- Pessimistic locking
- Atomic SQL update
- Distributed lock where required
- Idempotency

## 11.6 Deadlock
Source pattern:
```text
Thread-1 → Lock-A ka wait
Thread-2 → Lock-B ka wait
```

Fix theme:
- Consistent lock ordering.
- Reduce lock scope.
- Avoid nested locks where possible.

---

# 12. STREAM API / LAMBDA

## 12.1 Must Know Operations
- `filter`
- `map`
- `flatMap`
- `reduce`
- `collect`
- `groupingBy`
- `partitioningBy`
- `counting`
- `summingInt`
- `averagingInt`
- `mapping`
- `collectingAndThen`
- `sorted`
- `distinct`
- `findFirst`
- `findAny`
- `max`
- `min`
- `anyMatch`
- `joining`

## 12.2 `map` vs `flatMap`
```text
map     → Stream<Stream<T>> when mapper returns Stream<T>
flatMap → Stream<T> after flattening nested streams
```

## 12.3 Employee Questions
- Employee ko ID se find karo.
- Highest salary per department.
- Top N employees per department.
- Sort by salary.
- Sort by salary then age.
- Group by department.
- Count employees per department.
- Salary condition ke basis par update.
- Employee names filter/map karke return karo.

## 12.4 Frequency Questions
- Character count.
- Number frequency.
- Top 3 frequent values.
- First non-repeating character.
- Duplicate elements.

### Scenario
**Question:** `List<Employee>` se department-wise highest salary employee chahiye.

**Answer approach:** `groupingBy(Employee::getDepartment)` ke baad each group par `max(Comparator.comparing(Employee::getSalary))` use karo.

## 12.5 Comparator Pitfall
Avoid:
```java
(a, b) -> b.getSalary() - a.getSalary()
```
when overflow is possible.

Prefer:
```java
Comparator.comparing(Employee::getSalary).reversed()
```
or
```java
Integer.compare(b.getSalary(), a.getSalary())
```

---

# 13. COLLECTIONS / HASHMAP

## 13.1 Collection Hierarchy
```text
Collection
 ├─ List
 │   ├─ ArrayList
 │   ├─ LinkedList
 │   └─ Vector
 └─ Set
     ├─ HashSet
     ├─ LinkedHashSet
     └─ TreeSet

Map
 ├─ HashMap
 ├─ LinkedHashMap
 ├─ TreeMap
 └─ ConcurrentHashMap
```

## 13.2 Core Differences
### ArrayList
- Dynamic array.
- Fast random access.

### LinkedList
- Doubly linked structure.
- Supports List/Deque behaviors.

### HashSet
- Unique values.
- Hash-based.

### LinkedHashSet
- Unique + insertion order.

### TreeSet
- Unique + sorted.
- Tree-based / Red-Black Tree implementation concepts.

### HashMap
- Key → value.
- Unique key.
- Average O(1) lookup.
- No guaranteed iteration order.

### LinkedHashMap
- HashMap-like lookup + predictable insertion/access order depending on configuration.

### TreeMap
- Sorted keys.
- O(log n) operations.

## 13.3 HashMap Internal Working
Interview focus:
- `hashCode()`
- bucket/index calculation
- collision
- equals check
- resizing
- load factor
- treeification concept in sufficiently large collision chains

## 13.4 HashMap vs ConcurrentHashMap
Know:
- Thread safety model.
- Concurrent access.
- Locking / CAS / bucket-level behavior concepts.
- Why synchronized map can have more coarse-grained contention.

## 13.5 Fail-Fast vs Fail-Safe
Question:
- Iterator modification detection and concurrent collection behavior.

---

# 14. CACHING / LRU / REDIS

## 14.1 Caching Policies
| Policy | Meaning |
|---|---|
| LRU | Least recently used removed |
| MRU | Most recently used removed |
| LFU | Least frequently used removed |
| MFU | Most frequently used removed |
| FIFO | Oldest insertion removed |
| Random | Random item removed |
| TTL | Expired item removed |

## 14.2 Custom LRU Cache
Question:
> Java Map use karke max size 100 ka custom LRU cache banao.

Know approach:
- `LinkedHashMap` access-order mode is a natural building block.
- Override `removeEldestEntry` to cap the size.

## 14.3 Spring Cache
- `@Cacheable`
- `@CacheEvict`
- Cache invalidation
- Cache misses

### Scenario
**Question:** API slow hai but DB query slow nahi hai. Kya check karoge?

**Answer:** External calls, network latency, serialization, thread pool, cache miss rate, connection pool, downstream service latency, CPU/memory and tracing.

---

# 15. MICROSERVICES

## 15.1 Core Concepts
- Service decomposition.
- API Gateway.
- Service Discovery.
- Sync communication.
- Async communication.
- Circuit breaker.
- Retry.
- Saga.
- Outbox.
- Idempotency.
- Distributed locking.
- Distributed tracing.

## 15.2 HTTP Clients
Source compares:
- HTTP Client
- RestTemplate
- RestClient
- WebClient
- FeignClient

### Quick mental model
| Client | Style |
|---|---|
| RestTemplate | Older synchronous/blocking |
| RestClient | Modern synchronous/blocking |
| WebClient | Reactive/non-blocking |
| FeignClient | Declarative interface-based |

## 15.3 Circuit Breaker
States:
```text
CLOSED → normal traffic
OPEN → calls blocked/fail-fast
HALF_OPEN → limited test calls
```

### Scenario
**Question:** Service C down hai aur user request immediately fail nahi honi chahiye.

**Answer:** Circuit breaker + fallback. Retry carefully use karo; otherwise retry storm ho sakta hai.

## 15.4 Saga
Scenario:
```text
Payment successful
   ↓
Order creation failed
```

Answer themes:
- Saga
- Compensation transaction
- Event-driven workflow
- Retry where safe

## 15.5 Outbox Pattern
```text
DB Transaction
   ↓
Outbox Table
   ↓
Publisher / Relay
   ↓
Kafka
```

Purpose:
- DB update aur event publish ke beech consistency gap reduce karna.

### Scenario
**Question:** DB me order save ho gaya but Kafka event publish nahi hua. Kaise solve karoge?

**Answer:** Transactional Outbox strong pattern hai: same DB transaction me business data + outbox event persist karo, then relay/publisher Kafka me event publish kare.

---

# 16. KAFKA — DEDICATED INTERVIEW BANK

> **This section is intentionally expanded because Kafka is frequently asked for Java/Spring microservices roles and source file had only a small Kafka section.**

## 16.1 Kafka Fundamentals
- Producer.
- Consumer.
- Broker.
- Topic.
- Partition.
- Consumer Group.
- Offset.

### Mental model
```text
Producer
   ↓
Topic
   ├── Partition 0
   ├── Partition 1
   └── Partition 2
         ↓
Consumer Group
```

## 16.2 Topic vs Partition
**Topic:** logical stream/category.

**Partition:** topic ka ordered append-only log segment; enables parallelism and scaling.

### Interview follow-up
**Q:** Kya same partition me ordering milti hai?

**A:** Yes, records within a partition maintain ordering. Global topic-wide ordering is not automatically guaranteed across multiple partitions.

## 16.3 Consumer Group
- Same group ke consumers partitions divide karke consume karte hain.
- Ek partition normally ek time par ek consumer within the same group ko assigned hota hai.
- Different consumer groups independently consume kar sakte hain.

### Scenario
**Q:** Producer ne ek message publish kiya aur do different consumer groups subscribed hain. Kya dono consume karenge?

**A:** Haan, separate consumer groups apne-apne offsets maintain karte hain, so both groups can consume the record.

## 16.4 Offset
- Partition me record position.
- Consumer progress ko track karne ke liye used.

### Scenario
**Q:** Consumer ne record process kiya but offset commit se pehle crash ho gaya.

**A:** Restart par last committed offset se processing continue ho sakti hai, so same record reprocessed ho sakta hai. This is why idempotent consumers matter.

## 16.5 Auto vs Manual Offset Commit
Know trade-off:
- Auto commit → simpler, but processing semantics can be less precise.
- Manual commit → processing completion ke baad offset commit karne par better control.

## 16.6 At-most-once / At-least-once / Exactly-once
### At-most-once
- At most one processing attempt.
- Duplicate risk low, loss risk possible depending on flow.

### At-least-once
- Message lost na ho, but duplicate processing possible.

### Exactly-once
- Stronger processing semantics, but end-to-end exactly-once depends on architecture and transactional boundaries.

## 16.7 Producer ACKS
- `acks=0`
- `acks=1`
- `acks=all`

Know:
- Higher acknowledgement strength generally means stronger durability guarantee and potentially more latency/overhead.

## 16.8 Replication / ISR
- Replication Factor → copies of partition data across brokers.
- ISR → In-Sync Replicas.
- Leader handles normal writes/reads for a partition; replicas replicate leader data.

## 16.9 Rebalancing
**Question:** Consumer group me new consumer join/leave ho gaya. Kya hota hai?

**Answer:** Partition assignments redistribute ho sakte hain; this is called consumer-group rebalancing.

## 16.10 Message Ordering
To maintain ordering:
- Keep related records in same partition.
- Use a stable message key so related messages route to same partition.

## 16.11 Idempotent Producer
Question:
> Producer duplicate message publish karne ka risk kaise reduce kare?

Know:
- Idempotent producer capability.
- Producer retries and acknowledgements.
- Application-level unique business/event IDs can further help downstream deduplication.

## 16.12 Kafka Error Handling
Know:
- Retry.
- Backoff.
- Error handler.
- DLT.
- Recovery.

Source pattern:
```text
Consumer exception
   ↓
DefaultErrorHandler
   ↓
Retry + Backoff
   ↓
DeadLetterPublishingRecoverer
   ↓
DLT
```

### Scenario
**Q:** DB down hai, Kafka consumer fail ho raha hai. Kya karoge?

**A:** Controlled retries + backoff; repeated permanent failures ko DLT bhejo; consumer processing idempotent rakho.

## 16.13 DLT
Dead Letter Topic failed messages ko isolate karta hai for later analysis/reprocessing.

## 16.14 Consumer Lag
Consumer lag = produced position aur consumer progress ke beech ka gap.

### Scenario
**Q:** Consumer lag continuously increase ho raha hai. Investigation?

**A:** Check consumer processing latency, downstream DB/API bottleneck, insufficient consumer concurrency/partitions, rebalances, errors/retries, batch size and resource saturation.

## 16.15 Throughput Optimization
Common levers:
- More partitions.
- More consumers (within partition-count limits).
- Batching.
- Compression.
- Producer `linger.ms` / `batch.size` tuning.
- Consumer concurrency.
- More brokers / capacity.
- Faster consumer logic.

### Scenario
**Q:** 10 million events/day handle karne hain. High-level design?

**A:** Estimate peak throughput first, choose suitable partition count, replicate topics, use multiple consumers in a group, batch/compress records, monitor lag, and make downstream processing idempotent. DB writes often become the bottleneck, so bulk/batched persistence may be necessary.

## 16.16 Kafka vs RabbitMQ
Know comparison around:
- Streaming/log model vs queueing/routing model.
- Replay.
- Partitioned throughput.
- Routing patterns.
- Consumer groups.
- Operational trade-offs.

## 16.17 Kafka Connect
Question:
- Kafka Connect kya hai?

Answer:
- Kafka aur external systems ke beech data integration ke liye framework.

## 16.18 Common Kafka Follow-ups
- Leader election kya hai?
- Replication factor kaise choose karoge?
- Partition count kaise decide karoge?
- Same message duplicate processing se kaise bachaoge?
- Consumer crash ho gaya to kya hoga?
- Kafka message “lost” ho gaya to investigation kaise karoge?
- Scheduled publishing kaise implement karoge?
- Producer/consumer monitoring kaise karoge?

---

# 17. AWS — DEDICATED INTERVIEW BANK

> **Expanded section for common Java/Spring Boot microservices interviews.**

## 17.1 Core Services
- EC2
- Lambda
- ECS
- EKS
- Fargate
- ECR
- S3
- RDS
- ElastiCache / Redis
- API Gateway
- ALB
- Route 53
- CloudFront
- IAM
- CloudWatch
- CloudTrail
- Auto Scaling
- EBS
- Secrets Manager

## 17.2 EC2 vs Lambda
### EC2
- You manage server/instance lifecycle.
- Long-running workloads possible.
- More OS-level control.

### Lambda
- Serverless execution model.
- Event-driven.
- Infrastructure management reduced.
- Execution/time/resource constraints apply.

### Scenario
**Q:** Simple event-driven image processing service banana hai. EC2 ya Lambda?

**A:** If workload is event-driven and fits Lambda execution constraints, Lambda can reduce server management. Long-running/highly customized workloads may favor containers/EC2.

## 17.3 ECS vs EKS vs Fargate
### ECS
AWS-native container orchestration.

### EKS
Managed Kubernetes control plane.

### Fargate
Serverless compute engine for containers; you don't manage the underlying host instances in the normal task execution model.

### Scenario
**Q:** Team ko containers run karne hain but Kubernetes operations nahi sambhalne. Kya consider karoge?

**A:** ECS + Fargate is a common simpler path if AWS-native container orchestration is sufficient.

## 17.4 ECR
- Docker image registry on AWS.
- CI/CD pipeline typically builds image and pushes to ECR.

## 17.5 S3
Interview questions:
- Why S3?
- Object storage vs block storage?
- Versioning?
- Lifecycle policy?
- Presigned URL?
- Access via IAM role?

## 17.6 RDS
- Managed relational DB.
- Backups / Multi-AZ / read replicas are common discussion areas.

## 17.7 ALB
- Application load balancing at HTTP/HTTPS layer.
- Target groups.
- Health checks.
- Listener rules.

## 17.8 API Gateway
- Routing/integration.
- Authentication/authorization integrations.
- Rate limiting/throttling.
- API exposure layer.

## 17.9 Route 53 / CloudFront
### Route 53
DNS service.

### CloudFront
CDN / edge caching layer.

### Architecture
```text
Client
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
RDS / Database
```

## 17.10 IAM User vs IAM Role
**IAM User:** identity primarily associated with human/application account credentials.

**IAM Role:** temporary/assumable permissions used by services, applications, users or workloads.

### Scenario
**Q:** EC2 ko S3 se JAR read karna hai. Access key code me hardcode karoge?

**A:** No. Prefer IAM role attached to the EC2 instance with least-privilege S3 read permissions.

## 17.11 CloudWatch vs CloudTrail
### CloudWatch
- Metrics.
- Logs.
- Alarms.
- Operational monitoring.

### CloudTrail
- API/activity auditing.
- Who did what / which AWS API call.

## 17.12 Auto Scaling
- Scale out = increase number of instances/tasks.
- Scale in = reduce number.
- Horizontal vs vertical scaling.

### Scenario
**Q:** CPU 95% hai but instance launch nahi ho raha.

Check:
1. CloudWatch metric.
2. Alarm.
3. Scaling policy.
4. ASG desired/min/max.
5. Launch template.
6. Subnets/capacity.
7. IAM/deployment errors.

## 17.13 High Traffic API
**Q:** API par 1 lakh requests/min aa rahi hain.

**Answer framework:**
- Load balancing.
- Horizontal scaling.
- Caching.
- DB read replicas where useful.
- Async processing with Kafka/SQS.
- CDN for cacheable content.
- Rate limiting.
- DB/query/index optimization.
- Observability and capacity testing.

## 17.14 Zero-Downtime Deployment
- Rolling deployment.
- Blue-green deployment.
- Canary deployment.

### Scenario
**Q:** Production deployment me downtime nahi chahiye.

**Answer:** Health checks + gradual rollout. Strategy can be rolling/blue-green/canary based on risk, infrastructure and rollback needs.

## 17.15 Memory Leak in Production
Check:
- Heap usage trend.
- GC behavior.
- Heap dump.
- Static collections.
- Unclosed resources.
- Cache growth.

Tools from source:
- VisualVM
- Eclipse MAT
- JProfiler

## 17.16 AWS Cost Question
**Q:** Infrastructure cost kaise reduce karoge?

**Answer framework:** Right-size instances/tasks, auto scale, remove idle resources, lifecycle S3/EBS resources, use appropriate managed/serverless options, monitor utilization, and avoid over-provisioning.

---

# 18. DOCKER — DEDICATED INTERVIEW BANK

## 18.1 Core Concepts
- Image.
- Container.
- Dockerfile.
- Registry.
- Layer/cache.
- Port mapping.
- Volume.
- Environment variables.
- Network.

## 18.2 Common Commands
```bash
docker build -t user-service:v1 .
docker run -d --name user-service -p 8080:8080 user-service:v1
docker ps
docker logs <container>
docker exec -it <container> sh
docker stop <container>
docker rm <container>
docker images
```

## 18.3 Image vs Container
- Image = immutable-ish template/artifact.
- Container = running instance of an image.

## 18.4 Port Mapping
```bash
-p 8080:8080
```
Means host port 8080 → container port 8080.

### Scenario
**Q:** Container start ho gaya but browser se API accessible nahi.

Check:
- App actually listening on expected port.
- Docker port mapping.
- Container logs.
- Host firewall/security group.
- Binding address if relevant.

## 18.5 Multi-stage Build
Common interview topic:
- Build dependencies image me permanently carry na karna.
- Smaller runtime image.

## 18.6 Environment Variables / Secrets
Never bake passwords/secrets into image. Inject via environment/config/secret management appropriate to deployment platform.

## 18.7 Docker Daily Work
Source mentions:
- Dockerfile update.
- Rebuild image.
- Local testing.
- Env variable issues.
- Startup issue troubleshooting.
- Resource limits.
- CI/CD pipeline failures.

## 18.8 Scenario: Container CrashLoop
Investigate:
1. `docker logs`
2. Exit code.
3. Environment variables.
4. Missing configuration.
5. Port conflict.
6. Application startup exception.
7. Resource limits.

---

# 19. KUBERNETES — DEDICATED INTERVIEW BANK

> **Newly added section because the source file does not contain a meaningful Kubernetes question bank.**

## 19.1 Core Architecture
```text
Kubernetes Cluster
 ├─ Control Plane
 │   ├─ API Server
 │   ├─ Scheduler
 │   ├─ Controller Manager
 │   └─ etcd
 │
 └─ Worker Nodes
     ├─ kubelet
     ├─ container runtime
     └─ Pods
```

## 19.2 Core Objects
- Pod
- Deployment
- ReplicaSet
- Service
- ConfigMap
- Secret
- Ingress
- Namespace
- Job
- CronJob
- StatefulSet
- DaemonSet
- Horizontal Pod Autoscaler
- PersistentVolume / PersistentVolumeClaim

## 19.3 Pod
Smallest deployable Kubernetes unit.

Usually contains one application container, but can contain sidecars as well.

### Scenario
**Q:** Pod restart ho raha hai repeatedly.

Investigate:
- `kubectl describe pod`
- `kubectl logs`
- previous container logs
- readiness/liveness probes
- image/config/secrets
- OOMKilled
- application startup failure

## 19.4 Deployment
- Desired state for stateless applications.
- Manages ReplicaSets and rolling updates.

## 19.5 ReplicaSet
Maintains desired number of pod replicas.

## 19.6 Service
Stable networking abstraction in front of pods.

Types to know:
- ClusterIP
- NodePort
- LoadBalancer

## 19.7 Ingress
HTTP/HTTPS routing into cluster, usually backed by an ingress controller.

## 19.8 ConfigMap vs Secret
- ConfigMap → non-sensitive configuration.
- Secret → sensitive values; still handle securely and understand encoding vs encryption/storage protections.

## 19.9 Liveness vs Readiness vs Startup Probe
### Liveness
Application unhealthy/stuck hai → restart consideration.

### Readiness
Pod traffic receive karne ke liye ready hai ya nahi.

### Startup
Slow-starting application ko startup complete hone ka time.

### Scenario
**Q:** Application 60 sec startup leti hai aur liveness probe 10 sec se fail ho rahi hai.

**Answer:** Startup probe configure karke startup window do; readiness/liveness ko application lifecycle ke according tune karo.

## 19.10 Rolling Update
- New replica set gradually scale up.
- Old gradually scale down.
- Health/readiness checks important.

## 19.11 HPA
Horizontal Pod Autoscaler:
- Pod count dynamically increase/decrease kar sakta hai based on metrics.

## 19.12 Resource Requests vs Limits
- Requests → scheduler ko baseline resource requirement.
- Limits → upper bound.

### Scenario
**Q:** Pod `OOMKilled` ho raha hai.

Check:
- Memory limit.
- Application heap settings.
- Actual memory usage.
- Memory leak.
- Request/limit sizing.

## 19.13 Common Kubernetes Commands
```bash
kubectl get pods
kubectl get deployments
kubectl get svc
kubectl describe pod <pod>
kubectl logs <pod>
kubectl logs <pod> --previous
kubectl exec -it <pod> -- sh
kubectl get events
kubectl apply -f deployment.yaml
kubectl rollout status deployment/user-service
kubectl rollout history deployment/user-service
kubectl rollout undo deployment/user-service
```

## 19.14 Scenario: Service Not Reachable
Investigate:
1. Pod status.
2. Readiness.
3. Service selector.
4. Service endpoints.
5. Container port vs service targetPort.
6. Ingress / load balancer.
7. Network policies.
8. DNS.
9. Application logs.

## 19.15 Scenario: One Pod Is Hot
Check:
- Uneven traffic.
- Requests/limits.
- HPA metrics.
- Service load distribution.
- Sticky session issues.
- Application-level bottleneck.

---

# 20. SPRING SECURITY / JWT

## 20.1 Authentication Flow
Source flow:
```text
Controller
 ↓
authenticationManager.authenticate()
 ↓
ProviderManager.authenticate()
 ↓
DaoAuthenticationProvider.authenticate()
 ↓
loadUserByUsername()
 ↓
PasswordEncoder.matches()
 ↓
Authentication object
 ↓
JWT generation
```

## 20.2 JWT
Questions:
- JWT advantages/disadvantages.
- Access token vs refresh token.
- Stateless authentication.
- Token expiry.
- Revocation challenges.

### Scenario
**Q:** Same user ka stolen JWT active hai. Immediately invalidate kaise karoge?

**Answer framework:** Short-lived access tokens, refresh-token strategy, token revocation/blacklist where required, credential/session invalidation design. Pure stateless JWT has revocation trade-offs.

## 20.3 Brute Force Protection
Source suggests:
- Redis
- Rate limiting
- Account lock
- Captcha

---

# 21. RATE LIMITING / RESILIENCE

## Rate Limiting
Controls request frequency.

Use cases:
- Login protection.
- Public API protection.
- Abuse prevention.
- Traffic shaping.

## Retry
Use only for transient failures.

Avoid retrying non-retryable business/validation errors.

## Circuit Breaker
Protects downstream service and prevents retry storms / cascading failure.

### Scenario
**Q:** API latency suddenly 2 sec → 10 sec.

Investigation:
- Application metrics.
- DB query plan.
- External API latency.
- Thread pool.
- Connection pool.
- CPU/memory.
- GC.
- cache hit rate.
- recent deployment.
- distributed trace.

---

# 22. OBSERVABILITY / PRODUCTION SUPPORT

## 22.1 Thread Dump
Use for:
- stuck threads
- deadlocks
- blocked threads
- thread starvation

## 22.2 Heap Dump
Use for:
- memory leak investigation
- retained objects
- unexpectedly growing collections

Tools in source:
- VisualVM
- Eclipse MAT
- JProfiler

## 22.3 Distributed Tracing
Source mentions Zipkin / Jaeger.

Question:
- Zipkin server kya karta hai?

Answer:
- Distributed request traces ko visualize/analyze karne me help karta hai, especially microservice call chains and latency breakdowns.

## 22.4 RCA
Standard structure:
1. Assess impact.
2. Check monitoring.
3. Identify root cause.
4. Mitigate.
5. Communicate.
6. Document RCA / prevention.

### Scenario
**Q:** 2 AM par production me payment API 500 de rahi hai.

Strong answer:
- Impact assess.
- Recent deployment/config changes.
- Logs + metrics + traces.
- Downstream dependencies.
- DB health.
- Mitigate via rollback/failover/degradation where possible.
- Communicate.
- Preserve evidence and complete RCA.

---

# 23. DESIGN PATTERNS

Source topics:
- Saga
- Outbox
- AOP
- Factory
- Creational patterns
- Adapter
- Chain of Responsibility
- Observer
- Singleton

## Singleton
Know:
- private constructor
- single instance intent
- thread-safety
- lazy/eager initialization
- enum singleton as a Java-specific robust option

## Adapter
Converts one interface into another expected by client.

## Chain of Responsibility
Request handlers ki chain; each handler can process or pass onward.

## Observer
Publisher/subject updates multiple observers when state/event changes.

## Factory
Object creation logic ko centralized/abstracted rakhta hai.

---

# 24. SOLID

## S — Single Responsibility
One class, one coherent responsibility/reason to change.

## O — Open/Closed
Open for extension, closed for modification.

## L — Liskov Substitution
Subtype base-type contract ko break nahi karna chahiye.

## I — Interface Segregation
Clients ko unnecessary methods depend karne par force mat karo.

## D — Dependency Inversion
High-level modules abstractions par depend karein, concrete implementations par nahi.

### Scenario
**Q:** `Bird` interface me `fly()` rakha but Ostrich fly nahi karta. SOLID issue?

**Answer:** LSP / interface design problem. Flying capability ko separate abstraction me extract karo.

---

# 25. SQL / DATABASE INTERVIEW BANK

## Fundamentals
- Normalization.
- ACID.
- Clustered vs non-clustered index.
- Composite index.
- Composite key.
- Query plan.
- `EXPLAIN ANALYZE`.
- `COUNT(*)` vs `COUNT(column)`.

## Must Practice Queries
### 2nd Highest Salary
```sql
SELECT MAX(salary)
FROM employee
WHERE salary < (
    SELECT MAX(salary) FROM employee
);
```

### 3rd / Nth Highest
```sql
SELECT salary
FROM (
    SELECT DISTINCT salary,
           DENSE_RANK() OVER (ORDER BY salary DESC) AS rnk
    FROM employee
) x
WHERE rnk = 3;
```

### Duplicate Names
```sql
SELECT empName, COUNT(*)
FROM employee
GROUP BY empName
HAVING COUNT(*) > 1;
```

### Department Count
```sql
SELECT d.depName, COUNT(e.empId)
FROM Department d
LEFT JOIN Employee e ON e.depid = d.depid
GROUP BY d.depName;
```

### Highest Salary Per Department
Use `MAX()` or window functions.

### Employee Without Department
Use `LEFT JOIN ... WHERE department.id IS NULL`.

### Scenario
**Q:** Query suddenly slow ho gayi.

Check:
- `EXPLAIN ANALYZE`
- index usage
- row estimates
- full table scans
- lock waits
- data volume growth
- query shape / joins
- recent schema changes

---

# 26. CI/CD / GIT

## CI/CD Flow
```text
Developer
 ↓
Git Commit / Push
 ↓
Pipeline Trigger
 ↓
Checkout
 ↓
Maven Build
 ↓
Unit Test
 ↓
SonarQube
 ↓
Docker Build
 ↓
Push Image to Registry / ECR
 ↓
Deploy
 ↓
Health Check
 ↓
Application Live
```

## Git Questions
- `git fetch` vs `git pull`.
- Merge conflict.
- Two developers same branch.
- Conflict resolution process.

## Scenario
**Q:** Production deployment ke baad error rate increase ho gaya.

Answer:
- Stop rollout / rollback if impact high.
- Check logs, metrics, traces.
- Compare old vs new version.
- Identify regression.
- Fix and redeploy with validation.

---

# 27. REACTIVE / WEBFLUX

Source:
- `Mono.zip`
- WebClient
- Reactive programming

Questions:
- Mono vs Flux.
- `Mono.zip` with multiple sources.
- Blocking vs non-blocking.
- Backpressure basics.

### Scenario
**Q:** 3 independent WebClient calls parallel combine karni hain.

**Answer:** Reactive composition with `Mono.zip(...)` is a common approach.

---

# 28. IMPORTANT SCENARIO-BASED INTERVIEW BANK

## Scenario 1 — API Slow
**Question:** API pehle 2 sec leti thi, ab 10 sec le rahi hai.

**Answer structure:**
1. Impact + metrics.
2. Recent deployment/config.
3. DB query plan.
4. External API latency.
5. Connection pool.
6. Thread pool / thread dump.
7. CPU/memory/GC.
8. Cache hit/miss.
9. Distributed tracing.
10. Mitigate + RCA.

## Scenario 2 — High Traffic
**Question:** Millions of requests aa rahi hain.

**Answer:**
- Load balancer.
- Horizontal scaling.
- Cache.
- Rate limiting.
- Async processing.
- DB optimization/read replicas.
- CDN.
- Circuit breaker.

## Scenario 3 — Duplicate Kafka Message
**Question:** Same Kafka message 2 baar process ho gaya.

**Answer:**
- At-least-once semantics can cause duplicates.
- Idempotent consumer.
- Unique event/transaction ID.
- Deduplication table/cache.
- Correct offset management.

## Scenario 4 — Payment Success, Order Failure
**Question:** Payment deduct ho gaya but order create nahi hua.

**Answer:**
- Saga.
- Compensation.
- Outbox/event-driven design where appropriate.
- Retry only for transient failures.

## Scenario 5 — DB and Kafka Inconsistent
**Question:** DB commit hua but Kafka publish fail.

**Answer:**
- Outbox pattern.
- Relay retries.
- Idempotent publishing/consumption.

## Scenario 6 — Scheduled Job Runs 3 Times
**Question:** App ke 3 instances hain and same cron 3 baar run ho raha hai.

**Answer:**
- Distributed lock.
- ShedLock / Redis lock / DB locking depending architecture.

## Scenario 7 — DB Connection Pool Exhausted
**Question:** `Cannot get JDBC Connection`.

**Answer:**
- Check Hikari metrics.
- Long-running queries.
- Connection leak.
- Pool sizing.
- Thread dump / query analysis.

## Scenario 8 — Memory Leak
**Question:** Memory continuously grows and eventually OOM.

**Answer:**
- Heap trend.
- GC logs.
- Heap dump.
- MAT/VisualVM.
- Static collections.
- Unbounded caches.
- Resource leaks.
- Retained object analysis.

## Scenario 9 — Deadlock
**Question:** API requests stuck.

**Answer:**
- Thread dump.
- Detect lock cycle.
- Consistent lock ordering.
- Reduce lock scope.

## Scenario 10 — Kubernetes Pod Crash
**Question:** Pod repeatedly restart ho raha hai.

**Answer:**
- `kubectl get pods`
- `kubectl describe pod`
- `kubectl logs`
- previous logs
- probes
- config/secrets
- image/startup error
- OOMKilled

## Scenario 11 — Kubernetes Service Down
**Question:** Pods running hain but service reachable nahi.

**Answer:**
- Service selector.
- Endpoints.
- targetPort/containerPort.
- Readiness.
- Ingress/LB.
- DNS/network policy.

## Scenario 12 — AWS Auto Scaling Not Working
**Answer:**
- CloudWatch metric/alarm.
- Scaling policy.
- ASG desired/min/max.
- Launch template.
- subnet/capacity.
- IAM/deployment errors.

## Scenario 13 — Gateway Down
**Question:** All APIs failing.

**Answer:**
- Gateway logs.
- routing rules.
- TLS/certificate.
- health.
- dependency.
- rollback/failover.

## Scenario 14 — Downstream Service Down
**Question:** Service C unavailable but user experience degrade nahi karni.

**Answer:**
- Circuit breaker.
- Fallback.
- Cached response.
- Async queue/event.
- Retry with bounded backoff.

## Scenario 15 — Login Brute Force
**Answer:**
- Rate limiting.
- Failed-attempt tracking.
- Redis.
- Progressive delay / lock.
- CAPTCHA where appropriate.

---

# 29. FAST REVISION — ONE-LINE ANSWERS

### Spring
- IoC → object creation/control framework ko delegate karna.
- DI → dependencies inject karna instead of creating them manually.
- Bean Scope → bean lifecycle/visibility scope.
- `@Transactional` → transactional boundary.

### Java
- Future → async result representation.
- CompletableFuture → async composition.
- ExecutorService → task execution management.
- Virtual Thread → lightweight JVM-managed thread.

### Kafka
- Topic → logical message stream/category.
- Partition → ordered log + parallelism unit.
- Offset → record position.
- Consumer Group → consumers cooperating for scalability.
- ISR → in-sync replicas.
- Rebalance → partition reassignment.
- DLT → failed-record destination.

### AWS
- EC2 → virtual server instances.
- Lambda → event-driven serverless compute.
- ECS → AWS container orchestration.
- EKS → managed Kubernetes.
- Fargate → serverless container compute.
- ECR → container image registry.
- S3 → object storage.
- RDS → managed relational database.
- CloudWatch → metrics/logs/alarms.
- CloudTrail → AWS API/activity audit.

### Kubernetes
- Pod → smallest deployable unit.
- Deployment → manages stateless app rollout/replicas.
- Service → stable networking abstraction for pods.
- Ingress → HTTP/HTTPS routing.
- ConfigMap → non-sensitive config.
- Secret → sensitive config object.
- HPA → horizontal pod scaling.

---

# 30. TOP 50 QUESTIONS TO PRACTICE FIRST

1. HashMap internally kaise work karta hai?
2. Hash collision kya hai?
3. `equals()` / `hashCode()` contract?
4. ConcurrentHashMap vs synchronizedMap?
5. Fail-fast vs fail-safe?
6. Stream `map` vs `flatMap`?
7. Highest salary per department using streams?
8. First non-repeating character?
9. Duplicate elements using streams?
10. `groupingBy` / `partitioningBy`?
11. Spring Boot startup flow?
12. Request lifecycle in Spring MVC?
13. IoC vs DI?
14. `@Component` / `@Service` / `@Repository`?
15. `@Bean` vs `@Component`?
16. `@Qualifier` vs `@Primary`?
17. Bean scope?
18. Bean lifecycle?
19. `@Profile` vs `@Conditional`?
20. `@Value` vs `@ConfigurationProperties`?
21. `@Valid` vs `@Validated`?
22. Global exception handling?
23. Lazy vs eager?
24. N+1 problem?
25. `@Transactional` rollback semantics?
26. Propagation REQUIRED vs REQUIRES_NEW?
27. Optimistic vs pessimistic locking?
28. Multiple database configuration?
29. Connection pool exhausted — investigation?
30. Kafka topic vs partition?
31. Consumer group kya hai?
32. Offset kya hai?
33. Rebalancing?
34. ACKS 0/1/all?
35. At-most/at-least/exactly-once?
36. Duplicate Kafka messages kaise handle karoge?
37. Kafka DLT kya hai?
38. Kafka lag kaise diagnose karoge?
39. Kafka throughput kaise improve karoge?
40. Circuit breaker kya hai?
41. Saga kya hai?
42. Outbox pattern kya hai?
43. EC2 vs Lambda?
44. ECS vs EKS vs Fargate?
45. IAM User vs Role?
46. CloudWatch vs CloudTrail?
47. Docker image vs container?
48. Kubernetes Pod vs Deployment vs Service?
49. Liveness vs Readiness vs Startup probe?
50. Production API slow / high-error issue kaise troubleshoot karoge?

---

# 31. HOW TO ANSWER AS A SENIOR CANDIDATE

For each important question use this structure:

**1. What is it?**

**2. Why do we use it?**

**3. How does it work internally?**

**4. Small code/example.**

**5. Alternatives.**

**6. Trade-offs / pitfalls.**

**7. Real project scenario.**

For production/scenario questions use:

```text
Impact
 ↓
Observation / Metrics
 ↓
Hypothesis
 ↓
Verification
 ↓
Mitigation
 ↓
Permanent Fix
 ↓
RCA / Prevention
```

---

# 32. SOURCE TOPICS PRESERVED

The uploaded source explicitly covers Spring Boot internal working, actual request/response cycle, lazy/eager/N+1, bean scopes/lifecycle, transaction propagation, multiple DBs, microservices patterns, connection pools, deadlock/thread stuck/latency, thread/heap dumps, circuit breaker, custom LRU cache, HTTP clients, stereotype annotations, dependency injection, validation, JSON/Jackson, JPA mappings, Java version features, Future/CompletableFuture/ExecutorService/Virtual Threads, volatile vs AtomicInteger, collection hierarchy, exceptions, and initial Kafka components. These topics have been retained and organized above.
