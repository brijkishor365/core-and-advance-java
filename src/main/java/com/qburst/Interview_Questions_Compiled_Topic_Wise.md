# Interview Questions — Compiled & Topic-Wise Study Bank

---

## 0. Study Priority

### Tier 1 — Must Prepare
1. Core Java + Collections
2. Java 8 Stream/Lambda
3. Spring Boot internals + REST
4. SQL/Database
5. Kafka
6. Microservices
7. Multithreading / CompletableFuture
8. AWS basics + deployment
9. Docker + CI/CD
10. Transactions / JPA

### Tier 2 — Strong Advantage
11. Spring Security / JWT
12. Design Patterns + SOLID
13. Redis / Caching
14. Production troubleshooting / observability
15. Java 17 / 21

### Tier 3 — Lower Priority From This Source
16. Reactive/WebFlux
17. React / JavaScript / HTML
18. Git
19. Behavioral / HR

---

# 1. PROJECT / INTRODUCTION / ARCHITECTURE

## 1.1 Self Introduction
- Introduce yourself.
- Tell me about yourself as a Java/Spring Boot developer.
- Explain your current/previous project.

## 1.2 Project Introduction
Source project mentioned:
- NRG Energy
- Java 21
- Spring Boot
- Microservices
- AWS Lambda
- Azure
- Docker
- SonarQube

### Project flow
```text
Client
  ↓
Route 53
  ↓
CloudFront / CDN
  ↓
API Gateway
  ↓
Login Service
  ↓
User Service
  ↓
Billing Service
  ↓
Payment Service
  ↓
Notification Service
```

One source variant also gives:
```text
Client → Route 53 → CDN → API Gateway → Load Balancer
       → Microservices → Redis → Database
```

### Business flow
1. User authenticates through Login Service.
2. User details are fetched from User Service.
3. Outstanding bill comes from Billing Service.
4. Payment Service processes payment through payment gateway.
5. Successful payment publishes an event.
6. Notification Service consumes event and sends email/SMS.

## 1.3 Project Interview Questions
- Explain your complete project architecture.
- Which microservice did you develop?
- Explain the complete request/response flow.
- Explain the ER diagram and table schema.
- How did you configure the database?
- What middleware did you use? Why?
- Why did you use microservices?
- Why so many microservices? What will you tell a stakeholder about cost?
- What production support did you provide?
- Which API did you consolidate?
- Tell me about a challenging project.
- Tell me about a production issue.
- Tell me about a failure.
- Which issue did you resolve recently?
- What was your deployment type?

---

# 2. CORE JAVA

## 2.1 Java Basics
- Java 8 / 11 / 17 / 21 important features.
- What is `System.out.println()` internally?
- Primitive vs wrapper types.
- Why `Integer a = 100; Integer b = 100;` may behave differently from `200`.
- `final` local variable behavior.
- `Optional.of(null)` vs `Optional.ofNullable(null)`.
- Immutable classes in Java.
- Externalization.
- ClassNotFoundException vs NoClassDefFoundError.
- Method overriding and checked/unchecked exceptions.
- Java 8 diamond problem.
- Interface default-method conflict.

### Java version timeline from source
| Version | Features mentioned |
|---|---|
| Java 8 | Stream API, Lambda |
| Java 11 | HTTP Client, `var` in lambda |
| Java 17 | Records, Sealed Classes |
| Java 21 | Virtual Threads, Record Patterns, Pattern Matching for switch |

## 2.2 Functional Interface / Lambda
- What is a functional interface?
- Why `@FunctionalInterface`?
- Lambda expression.
- Method reference.
- Default/static interface methods.

Source example:
```java
@FunctionalInterface
interface AddNumber {
    Integer addNumber(Integer a, Integer b);
}

AddNumber fn = (a, b) -> a + b;
Integer sum = fn.addNumber(10, 20);
```

## 2.3 OOP / Interface Questions
- Interface vs class.
- Multiple interfaces with same default method.
- How to resolve default-method conflict?
- Composition vs inheritance.
- Dependency Inversion.

Example from source:
```java
interface A {
    default void show() {
        System.out.println("A");
    }
}

interface B {
    default void show() {
        System.out.println("B");
    }
}

class Test implements A, B {
    // must resolve the conflict explicitly
}
```

---

# 3. COLLECTIONS / HASHMAP / OBJECT EQUALITY

## 3.1 High Priority Questions
- HashMap internal working.
- How values are stored in HashMap.
- Hash collision.
- `hashCode()` and `equals()`.
- HashMap vs ConcurrentHashMap.
- ConcurrentHashMap vs synchronizedMap.
- Fail-fast vs fail-safe.
- Set / HashSet / LinkedHashSet / TreeSet.
- List / LinkedList.
- PriorityQueue.
- BlockingQueue.
- Map conversions.
- Why use `Set<Integer> set = new HashSet<>(otherList)` before `filter(set::contains)`?
- TreeSet with reverse comparator.
- `LinkedHashMap` for insertion order.

### HashMap index idea from source
```java
Integer hcode = "amit".hashCode();
Integer index = hcode & (16 - 1);
```
Source notes this as the bucket-index idea with initial capacity 16.

## 3.2 Fail-Fast vs Fail-Safe
Question:
- Fail-fast vs fail-safe with example.

## 3.3 Equality
Question:
- Why must `equals()` and `hashCode()` be consistent?
- What happens if all objects return the same hash code?
- Implement `equals()` / `hashCode()` for Employee.

Source contains an Employee example using:
```java
return Objects.hash(name, age, salary);
```
and also a deliberately simplistic constant hash-code example. Treat the latter as a discussion case, not a preferred implementation.

## 3.4 Collections Ordering
- HashMap order?
- LinkedHashMap insertion order.
- TreeSet sorting.
- `Collections.frequency`.
- `distinct()`.

---

# 4. JAVA STREAM API / LAMBDA

This is one of the **most repeated areas** in the source.

## 4.1 Basic Stream Questions
- `filter`, `map`, `flatMap`, `reduce`, `collect`.
- `groupingBy`.
- `counting`.
- `distinct`.
- `sorted`.
- `findFirst`, `findAny`, `max`, `min`.
- `anyMatch`.
- `mapToInt`, `sum`, `average`.
- `joining`.
- `Function.identity()`.
- Method references.
- Why `flatMap` returns a flattened stream.
- What happens with `map` when mapping to a Stream?
- Stream lazy execution.
- Intermediate vs terminal operations.
- Parallel stream considerations.

### Important source example: `flatMap`
```java
entrySet().stream()
    .flatMap(entry -> entry.getValue().stream().limit(2))
    .forEach(System.out::println);
```

Concept from source:
```text
map     → Stream<Stream<T>>
flatMap → Stream<T>
```

## 4.2 Employee Stream Problems
- Find employee name by employee id.
- Find highest salary employee in each department.
- Find top 2 employees from each department.
- Find Nth highest salary.
- Sort employees by salary.
- Sort by salary then age.
- Group employees by department.
- Count employees by department.
- Increase salary of employees below a threshold.
- Find employees with duplicate salary.
- Find employee with highest salary per department.
- Find second highest salary per department.
- Get employees based on condition and return only names.
- Group by department using `LinkedHashMap`.

### Example: salary sorting
Source repeatedly uses:
```java
employees.stream()
    .sorted((a, b) -> b.getSalary() - a.getSalary())
```

Source also asks:
> Why is `b.getSalary() - a.getSalary()` dangerous?

This is a comparator-overflow discussion. Prefer `Comparator.comparing(...)` / `Integer.compare(...)`.

### Example: group and top 2
```java
employees.stream()
    .sorted(Comparator.comparing(Employee::getSalary).reversed())
    .collect(Collectors.groupingBy(Employee::getDepartment))
    .entrySet()
    .stream()
    .flatMap(entry -> entry.getValue().stream().limit(2))
    .forEach(System.out::println);
```

## 4.3 Number / String Stream Problems
- Sum of even numbers.
- Count frequencies of numbers.
- Find top 3 frequent numbers.
- First non-repeating character.
- Find duplicate elements.
- Count vowels in words.
- Group words by length.
- Group strings by first character.
- Character frequency.
- String compression / run-length encoding.
- Find anagrams.
- Merge arrays using `IntStream.concat`.
- Sort integer array.
- Find missing digit.
- Palindrome.
- Prime number.
- Non-matching values.
- Get maximum / minimum object by comparator.
- Latest `LocalDateTime`.

### Sum of even numbers
```java
int sum = numList.stream()
    .filter(num -> num % 2 == 0)
    .reduce(0, (a, b) -> a + b);
```

### Frequency
```java
Map<String, Long> map =
    Arrays.stream(s.split(""))
        .collect(Collectors.groupingBy(
            Function.identity(),
            Collectors.counting()));
```

### First non-repeating character
Source approach:
```java
Arrays.stream(str.split(""))
    .filter(ch -> Collections.frequency(list, ch) == 1)
    .findFirst();
```

## 4.4 `groupingBy` Ordering
Source explicitly notes:
```java
.collect(Collectors.groupingBy(
    Function.identity(),
    LinkedHashMap::new,
    Collectors.counting()));
```

and:
```java
.collect(Collectors.toMap(
    Map.Entry::getKey,
    Map.Entry::getValue,
    (a, b) -> a,
    LinkedHashMap::new));
```

Question:
- Where does `LinkedHashMap::new` go in `groupingBy` vs `toMap`?

---

# 5. CODING / DSA

## 5.1 Strings
- Reverse a string.
- Palindrome.
- First non-repeating character.
- Count every character.
- String compression.
- Remove adjacent duplicates.
- Longest substring with K distinct characters.
- Valid parentheses / balanced brackets.
- Anagram grouping.
- Largest word / second largest word.
- Character count.
- Middle character(s) of a string.

### String compression examples from source
```text
aabbbcccaaacccc → 2a3b3c3a4c
aaabbaacccc     → a3b2a2c4
111baaabbccccbbb
```

## 5.2 Arrays
- Sort 0/1 array in one loop.
- Merge two arrays.
- Find target pair using two pointers.
- Find subarrays whose sum equals target.
- Best Time to Buy and Sell Stock.
- Find missing digit/number.
- Sort 3-digit numbers by middle digit.
- Largest number from integer array.
- Sliding window problems.
- Equal number of 0 and 1 in longest contiguous subarray.

### Complexity
Source cheat sheet:
```text
arr[0]                 → O(1)
Single loop            → O(n)
Nested loop            → O(n²)
HashMap/HashSet n      → O(n) time / O(n) space
Binary search          → O(log n)
```

## 5.3 Stack Problems
- Remove adjacent duplicate elements.
- Balanced brackets.

Source uses `Stack<String>` for adjacent duplicate removal.

## 5.4 Popular DSA
- Best Time to Buy and Sell Stock.
- Longest substring with K distinct characters.
- Sliding window.
- Two pointers.
- Largest formed number.
- Merge intervals.

---

# 6. SPRING CORE / SPRING BOOT

## 6.1 Core Questions
- What is IoC?
- What is Dependency Injection?
- `@Component` vs `@Service` vs `@Repository`.
- `@Bean`.
- Multiple beans implementing same interface: what happens with autowiring?
- Bean scopes.
- Bean lifecycle.
- `@Configuration`.
- `@Profile`.
- `@Conditional`.
- `@Value` vs `@ConfigurationProperties`.
- AOP.
- `@Transactional`.
- Spring Boot internal working.

## 6.2 Spring Boot Startup Flow
Source gives:
```text
main()
  ↓
SpringApplication.run()
  ↓
Create Environment
  ↓
Create ApplicationContext
  ↓
Component Scan
  ↓
Bean Definitions
  ↓
Create Beans
  ↓
Dependency Injection
  ↓
Auto Configuration
  ↓
Start Embedded Tomcat
  ↓
Register DispatcherServlet
  ↓
Application Ready
```

## 6.3 Request Flow
```text
Browser
  ↓
Tomcat
  ↓
DispatcherServlet
  ↓
Controller
  ↓
Service
  ↓
Repository
  ↓
Database
```

Response reverses back through the layers.

## 6.4 Bean Lifecycle
Source:
1. Constructor
2. Dependency Injection
3. `@PostConstruct`
4. Bean ready
5. `@PreDestroy`
6. Bean destroyed

## 6.5 Conditional / Profile
Questions:
- `@Conditional` kya hai?
- `@Profile` kya hai?
- Difference between `@Profile` and `@Conditional`.

Source example:
```java
@Configuration
public class AppConfig {

    @Bean
    @Profile("dev")
    public DataSource devDataSource() { ... }

    @Bean
    @Profile("prod")
    public DataSource prodDataSource() { ... }
}
```

`@Conditional` source example uses environment property `app.env=prod`.

## 6.6 Spring Boot Configuration
- How to load custom JSON/properties into `application.properties` / YAML?
- `@ConfigurationProperties` vs `@Value`.
- Multiple databases in Spring Boot.
- Multiple `DataSource`, `EntityManagerFactory`, `TransactionManager`.
- One API calling 3 different databases.

---

# 7. SPRING MVC / REST API / VALIDATION

## 7.1 REST Annotations
- `@RestController`
- `@RequestMapping`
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
- `ResponseEntity`
- `produces`
- `consumes`

## 7.2 API Questions
- How does an API request reach the correct controller?
- Write a GET/POST/PUT/DELETE API.
- Which HTTP status codes do you use?
- Swagger vs Postman.
- How to return JSON/XML?
- DTO vs entity.
- Interface projection.
- Copy only required fields to DTO.

Source API example:
```java
@GetMapping("/emp/{id}")
// /emp/1
service.getEmp(id);
```

## 7.3 Validation
- `@Valid` vs `@Validated`.
- Validation groups using:
```java
@Validated(Create.class)
@Validated(Update.class)
```

Question:
- How does the API behave when validation fails?
- How do you hit create/update endpoints with validation groups?

## 7.4 Exception Handling
- Global exception handling.
- `@RestControllerAdvice`.
- `@ExceptionHandler`.
- Checked vs unchecked exception.
- Catch order.
- `finally`.

Source exception example highlights the need to understand catch ordering:
```java
try {
    int result = 10 / 0;
}
catch (ArithmeticException e) { ... }
catch (Exception e) { ... }
finally { ... }
```

---

# 8. SPRING TRANSACTIONS / JPA / HIBERNATE

## 8.1 `@Transactional`
Questions:
- Why use `@Transactional`?
- Checked exception rollback?
- Runtime exception rollback?
- `rollbackFor = Exception.class`.
- Transaction propagation.
- What happens when `@Transactional` is on a private method?
- Self-invocation / proxy behavior.
- Transaction consistency.

Source examples discuss:
```java
@Transactional
```
vs
```java
@Transactional(rollbackFor = Exception.class)
```

## 8.2 Transaction Propagation
Source list:
| Propagation | Source meaning |
|---|---|
| REQUIRED | Join existing or create new |
| REQUIRES_NEW | Always new transaction |
| SUPPORTS | Join if transaction exists |
| NOT_SUPPORTED | Transaction suspend |
| MANDATORY | Transaction must exist |
| NEVER | Transaction must not exist |
| NESTED | Nested transaction |

## 8.3 JPA Mapping
- `@Entity`
- `@Id`
- `@GeneratedValue`
- `@Column`
- `@Enumerated(EnumType.STRING)`
- `@ManyToOne`
- `@OneToMany`
- `@JoinColumn`
- `mappedBy`
- `@Embeddable`
- `@EmbeddedId`

Source mapping:
```java
@Entity
class Employee {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}
```

## 8.4 Fetching
- LAZY vs EAGER.
- `FetchType.LAZY`.
- What happens when collection is accessed later?

Source:
```java
FetchType.LAZY
```

## 8.5 Locking
- Pessimistic locking.
- Optimistic locking.
- `@Version`.
- Atomic update.
- Race conditions.

Source pessimistic example:
```java
@Lock(LockModeType.PESSIMISTIC_WRITE)
```

Source atomic SQL:
```sql
UPDATE ticket
SET available_seats = available_seats - 1
WHERE id = 101
  AND available_seats > 0;
```

---

# 9. DATABASE / SQL

## 9.1 Database Fundamentals
- Normalization.
- ACID properties.
- Clustered vs non-clustered index.
- Composite index.
- Composite key.
- How to verify whether an index is used.
- Query execution plan / `EXPLAIN ANALYZE`.
- Connection pooling.
- PostgreSQL function.
- PostgreSQL procedure.

## 9.2 SQL Interview Queries

### 2nd highest salary
```sql
SELECT MAX(salary)
FROM employee
WHERE salary < (
    SELECT MAX(salary)
    FROM employee
);
```

### Nth / 3rd / 4th highest salary
Source uses `DENSE_RANK()` and `LIMIT/OFFSET`.

```sql
SELECT salary
FROM (
    SELECT DISTINCT salary,
           DENSE_RANK() OVER (ORDER BY salary DESC) AS rnk
    FROM employee
    WHERE salary IS NOT NULL
) x
WHERE rnk = 3;
```

### Duplicate records
```sql
SELECT empName, COUNT(*)
FROM employee
GROUP BY empName
HAVING COUNT(*) > 1;
```

### Same salary
```sql
SELECT salary, COUNT(salary)
FROM employee
GROUP BY salary
HAVING COUNT(salary) > 1;
```

### Employee count per department
```sql
SELECT d.depName, COUNT(e.empId)
FROM Department d
LEFT JOIN Employee e ON e.depid = d.depid
GROUP BY d.depName;
```

### Departments with no employees
```sql
SELECT d.*
FROM Department d
LEFT JOIN Employee e ON d.id = e.dept_id
WHERE e.id IS NULL;
```

### Employees without department
Source contains:
```sql
SELECT e.*
FROM Employee e
LEFT JOIN Department d ON e.deptId = d.id
WHERE d.id IS NULL;
```

### Highest salary in each department
```sql
SELECT d.deptName, MAX(e.salary)
FROM Department d
LEFT JOIN Employee e ON e.depid = d.id
GROUP BY d.id, d.deptName;
```

### Find employees joined in last 30 days
```sql
SELECT empName
FROM Employee
WHERE joiningDate >= CURDATE() - INTERVAL 30 DAY;
```

### Find name containing abc
```sql
SELECT name
FROM employee
WHERE name LIKE '%abc%';
```

### Delete duplicate records
Source example:
```sql
DELETE FROM Employee
WHERE id NOT IN (
    SELECT MIN(id)
    FROM Employee
    GROUP BY name, mobile
);
```

### `COUNT(*)` vs `COUNT(column)`
Source asks:
```sql
SELECT COUNT(*), COUNT(salary)
FROM employees;
```

Understand that `COUNT(column)` ignores NULLs.

---

# 10. KAFKA

This is another **very high-frequency** topic in the source.

## 10.1 Core Questions
- What is Kafka?
- Topic vs partition.
- Partition vs broker.
- Consumer group.
- Offset.
- Producer acknowledgement: `acks=0,1,all`.
- Replication factor.
- ISR.
- Rebalancing.
- Auto commit vs manual commit.
- At-most-once / At-least-once / Exactly-once.
- Message ordering.
- Idempotent producer.
- Producer retry.
- Consumer lag.
- Leader election.
- Kafka cluster.
- Kafka Connect.
- Scheduled message publishing.
- Kafka vs RabbitMQ.
- DLT / Dead Letter Topic.
- Global exception handling.
- Kafka throughput optimization.
- Consumer crash before offset commit.
- Duplicate message processing.
- 10 million events/day architecture.

## 10.2 One-Line Mental Model
```text
Offset         → message position in partition
Partition      → parallelism
Consumer Group → scalability
Replication    → fault tolerance
ACK=all        → highest acknowledgement reliability
Rebalancing    → partition redistribution
DLT            → failed-message storage
ISR            → in-sync replicas
```

## 10.3 Consumer Group
Question:
> Producer publishes a message and two different consumer groups subscribe. Will both receive the message?

Core idea:
- Different consumer groups maintain separate offsets, so each group can consume the message.

## 10.4 Offset / Crash
Question:
> Consumer processed messages but crashed before commit. What happens?

Key concepts:
- If the offset was not committed, the message can be consumed again.
- This can produce duplicate processing.
- Use idempotency / deduplication where required.

## 10.5 Kafka Error Handling
Source configuration:
```java
@Bean
public DefaultErrorHandler errorHandler(
        KafkaTemplate<Object, Object> kafkaTemplate) {

    DeadLetterPublishingRecoverer recoverer =
        new DeadLetterPublishingRecoverer(kafkaTemplate);

    FixedBackOff backOff =
        new FixedBackOff(2000L, 3);

    return new DefaultErrorHandler(recoverer, backOff);
}
```

Source mental model:
```text
Consumer failure
    ↓
DefaultErrorHandler
    ↓
retry/backoff
    ↓
DeadLetterPublishingRecoverer
    ↓
DLT
```

Source commonly refers to:
```text
orders-topic
orders-topic-dlt
```

## 10.6 Throughput
Source answer:
- Increase partitions.
- Increase consumers.
- Batch messages.
- Enable compression.
- Tune `linger.ms` and `batch.size`.
- Increase consumer concurrency.
- More brokers for capacity.
- Optimize consumer logic.

## 10.7 Kafka “Messages Lost” Investigation
Source sequence:
```text
Producer logs
   ↓
Kafka topic offset
   ↓
Consumer group offset
   ↓
DLQ/DLT
   ↓
Retention policy
   ↓
Broker logs
```

Question:
> Lost hua hai ya consume ho chuka hai?

---

# 11. MICROSERVICES

## 11.1 Architecture
Source current-project architecture:
```text
API Gateway
Eureka Service Discovery
User Service
Order Service
Payment Service
Notification Service
Kafka
PostgreSQL
Redis Cache
```

## 11.2 Communication
- Synchronous vs asynchronous communication.
- REST.
- Feign Client.
- RestClient.
- Kafka event-driven communication.
- How does service know another service is down?
- Service-to-service certificates.
- Service discovery.
- API Gateway.

## 11.3 Microservice Design Patterns
Source priority:
| Pattern | Importance |
|---|---|
| API Gateway | ⭐⭐⭐⭐⭐ |
| Service Discovery | ⭐⭐⭐⭐⭐ |
| Circuit Breaker | ⭐⭐⭐⭐⭐ |
| Saga | ⭐⭐⭐⭐⭐ |
| Event-Driven | ⭐⭐⭐⭐⭐ |
| CQRS | ⭐⭐⭐⭐ |
| Retry | Important |

## 11.4 Circuit Breaker
Question:
> Service C down hai; user request fail nahi honi chahiye.

Source answer:
- Circuit Breaker
- Fallback
- Retry
- Cache response
- Async processing
- Resilience4j

Definition:
> Repeatedly failing service ko continuously call karne se protect karta hai.

## 11.5 Saga
Question:
> Payment deduct ho gaya but order create nahi hua.

Source answer:
- Saga Pattern
- Compensation Transaction
- Event-driven architecture
- Retry

Question:
> Large microservice architecture ke liye Saga kaise use karoge?

## 11.6 Consistency
Question:
> Microservice ko consistent kaise banaoge?

Source also contains:
```text
DB Transaction
   ↓
Outbox Table
   ↓
Kafka Publisher
```

Outbox Pattern is used in source for DB/Kafka consistency and avoiding lost events.

## 11.7 Eureka Failure
Question:
> Eureka down ho gaya to kya hoga?

Source answer:
- Already registered services cache se continue kar sakti hain.
- New registrations / discovery can be impacted.
- Production me Eureka cluster.

## 11.8 API Gateway
Spring Cloud Gateway use cases from source:
- Routing
- Authentication
- Rate limiting
- Logging
- Load balancing

Question:
> API Gateway down ho gaya to kya karoge?

Source investigation:
- Gateway logs
- Routing rules
- SSL certificate
- Recent deployment
- Rollback / restart / failover

---

# 12. SPRING SECURITY / JWT

## 12.1 JWT
- JWT advantages.
- JWT disadvantages.
- JWT flow.

## 12.2 Spring Security Authentication Flow
Source:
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
JWT token generation
```

## 12.3 Brute Force / Login Security
Source suggests:
- Redis
- Rate limiting
- Account lock
- Captcha

Question:
> User 5 times login fail hua, kaise detect/block karoge?

Important distinction in the source:
- Rate limiter controls request frequency.
- Failed-login tracking / account lock controls authentication abuse.

---

# 13. MULTITHREADING / CONCURRENCY

## 13.1 Core Questions
- Thread vs process.
- Runnable vs Callable.
- ExecutorService.
- ThreadPool.
- `join()`.
- AtomicInteger.
- synchronized.
- Race condition.
- Deadlock.
- Distributed locking.
- Thread dump.
- Thread leak.
- Memory leak.
- Virtual Thread.
- BlockingQueue.
- CompletableFuture.

## 13.2 `join()`
Source:
```java
t1.start();
t2.start();
t3.start();
t3.join();
System.out.println("Hello");
```

Question:
- What does `join()` do?

## 13.3 AtomicInteger
Source has two-thread odd/even printing using AtomicInteger.

Understand:
- Atomic increment is thread-safe.
- It does not automatically guarantee desired output sequencing unless coordination exists.

## 13.4 Deadlock
Source:
```text
Thread-1 waiting for Lock-A
Thread-2 waiting for Lock-B
```

Fix suggested:
- Consistent lock ordering.

## 13.5 Distributed Lock
Scenario:
> 3 instances same scheduled job chala rahi hain.

Solutions listed:
- Distributed Lock
- ShedLock
- Redis Lock

## 13.6 BlockingQueue
Source asks producer/consumer implementation using BlockingQueue.

## 13.7 ExecutorService
Question:
- What is ExecutorService?
- What are its benefits?

---

# 14. COMPLETABLEFUTURE / ASYNC PROCESSING

## 14.1 Parallel Calls
Source example:
```java
CompletableFuture<User> userFuture = userService.getUser(userId);
CompletableFuture<List<Order>> ordersFuture = orderService.getOrders(userId);
CompletableFuture<List<Payment>> paymentsFuture = paymentService.getPayments(userId);

return CompletableFuture.allOf(
        userFuture,
        ordersFuture,
        paymentsFuture
).thenApply(v -> {
    return new UserProfileResponse(
        userFuture.join(),
        ordersFuture.join(),
        paymentsFuture.join()
    );
});
```

Question:
> Kya ye approach sahi hai?

## 14.2 With Executor
Source also combines:
- `CompletableFuture.supplyAsync`
- custom executor
- virtual-thread-per-task executor

Question:
- When should you pass your own executor?
- What happens if you use the default common pool?
- How do you handle exceptions?

## 14.3 Async API
Question:
> RestClient se asynchronous call hota hai ya nahi?

Need to distinguish the client API from async execution model.

---

# 15. VIRTUAL THREADS / JAVA 21

## 15.1 Java 21 Questions
- What are Virtual Threads?
- How are they different from platform threads?
- What happens with blocking calls such as `Thread.sleep()`?
- When should you use them?
- What should you not expect from them?

Source explicitly focuses on:
- Virtual Threads ⭐⭐⭐⭐⭐
- Pattern Matching for switch ⭐⭐⭐⭐⭐
- Record Patterns ⭐⭐⭐⭐
- Sequenced Collections ⭐⭐⭐
- Structured Concurrency ⭐⭐⭐
- Scoped Values ⭐⭐⭐

## 15.2 Record Patterns
Source example:
```java
record Person(String name, int age) {}

if (obj instanceof Person(String name, int age)) {
    System.out.println(name + ":" + age);
}
```

## 15.3 Record vs Lombok `@Data`
Question:
- Record vs Lombok `@Data`.
- When would you use a record vs DTO/class?

---

# 16. DESIGN PATTERNS / SOLID

## 16.1 Design Patterns
Source explicitly asks:
- Factory Pattern.
- Creational patterns.
- Adapter Pattern.
- Chain of Responsibility.
- Observer Pattern.
- Singleton.
- Saga.
- Microservice design patterns.

## 16.2 Singleton
Source implementation:
```java
class Singleton {
    private static Singleton singleton;

    private Singleton() {}

    static synchronized Singleton getInstance() {
        if (singleton == null)
            singleton = new Singleton();
        return singleton;
    }
}
```

Question:
- Singleton characteristics.
- Thread safety.
- Better alternatives.

## 16.3 SOLID
### S — Single Responsibility
One class should have one reason to change.

### O — Open/Closed
Open for extension, closed for modification.

### L — Liskov Substitution
Subtype should be safely substitutable for its base type.

Source uses the classic bird/flying example:
- Parrot can fly.
- Ostrich cannot fly.
- Avoid forcing non-flying birds into a flying contract.

### I — Interface Segregation
Source uses separate `Print` and `Scan` interfaces.

### D — Dependency Inversion
High-level logic should depend on abstractions rather than concrete implementations.

---

# 17. AWS

## 17.1 AWS Core
- EC2
- IAM User vs IAM Role
- S3
- RDS
- Lambda
- ECS
- ECR
- EKS
- Fargate
- CloudWatch
- CloudTrail
- Elastic Beanstalk
- Route 53
- CloudFront
- API Gateway
- ALB
- Auto Scaling
- EBS

## 17.2 IAM
Question:
> IAM Role aur IAM User me difference?

## 17.3 Monitoring
Question:
> CloudWatch vs CloudTrail?

Source also mentions:
- Memory leak check.
- Idle EBS.
- High throughput.

## 17.4 AWS Microservice Architecture
Source:
```text
Client
  ↓
Route 53
  ↓
CloudFront
  ↓
API Gateway
  ↓
ALB
  ↓
Microservice
  ↓
Redis
  ↓
Database
```

Without AWS:
```text
Client
  ↓
Load Balancer
  ↓
API Gateway
  ↓
Microservices
  ↓
Redis
  ↓
Database
```

## 17.5 High Traffic API
Question:
> 1 lakh requests/min aa rahi hain. Kya karoge?

Source answer:
- ALB
- Auto Scaling
- Redis caching
- Read replicas
- Async processing with Kafka/SQS
- CDN
- Rate limiting

Another source variant:
- Load Balancer
- Horizontal scaling
- Caching
- Async processing
- DB indexing
- Rate limiting
- CDN
- Circuit breaker

## 17.6 Slow API Investigation
Source checklist:
1. CloudWatch / APM / logs
2. CPU
3. Memory
4. DB query / execution plan
5. Thread dump
6. GC logs
7. External API latency
8. Recent deployment
9. Connection pool
10. Cache misses
11. Network latency
12. Microservice hops
13. Serialization

## 17.7 Auto Scaling
Question:
> CPU 95% hai but new instance launch nahi hua.

Check:
- CloudWatch alarm
- Scaling policy
- Target group
- Auto Scaling Group

## 17.8 EC2 + Spring Boot Deployment
Source flow:
```text
JAR
 ↓
S3
 ↓
EC2 User Data
 ↓
Java install
 ↓
aws s3 cp
 ↓
java -jar
```

Common commands from source:
```bash
yum update -y
yum install -y java-21-amazon-corretto
aws s3 cp s3://.../app.jar .
nohup java -jar app.jar --server.port=8080 > app.log 2>&1 &
```

## 17.9 ALB + Auto Scaling
Source setup:
```text
Internet
   ↓
ALB :80
   ↓
Target Group :8080
   ↓
EC2 / Auto Scaling Group
   ↓
Spring Boot
```

Health check mentioned:
```text
/actuator/health
```

---

# 18. DOCKER / CONTAINERS

## 18.1 Docker Interview Questions
- Why Docker?
- Dockerfile.
- Image vs container.
- Build image.
- Run container.
- Stop/remove container.
- Port mapping.
- Environment variables.
- Resource limits.
- Container troubleshooting.
- Daily Docker work.
- ECR.

## 18.2 Daily Docker Work
Source mentions:
- Dockerfile update.
- Rebuild image after dependencies change.
- Local testing.
- Environment variable fixes.
- Container startup troubleshooting.
- CPU/memory limit discussions.
- CI/CD failures.

## 18.3 Important command concepts
Source:
```bash
docker stop <container-id>
docker run ...
```

Example:
```bash
docker run -d --name user-service -p 8080:8080 user-service:v1
```

---

# 19. CI/CD / JENKINS / AZURE DEVOPS

## 19.1 CI/CD Flow
Source canonical flow:
```text
Developer
  ↓
Git Commit / Push
  ↓
CI Pipeline
  ↓
Checkout latest code
  ↓
Maven Build
  ↓
Unit Test
  ↓
SonarQube
  ↓
Create JAR
  ↓
Docker Build
  ↓
Push image to ECR
  ↓
Deploy ECS
  ↓
Health Check
  ↓
Old container stop / rollout
  ↓
Application Live
```

## 19.2 Jenkins Pipeline Topics
- Checkout.
- `mvn clean package`.
- Unit testing.
- Docker build.
- Docker registry login.
- Docker push.
- Deploy DEV.
- QA approval.
- Deploy QA.
- UAT approval.
- Deploy UAT.
- Production approval.
- Deploy PROD.
- Failure/success post actions.

## 19.3 Deployment Strategies
- Blue-Green.
- Rolling.
- Canary.
- Rollback.

Question:
> ECS me rollback pipeline se hoga ya manual command se?

This depends on the deployment setup; source flags it as an interview question.

---

# 20. REDIS / CACHING / RATE LIMITING

## 20.1 Redis
- Why Redis?
- Redis as cache.
- Redis in microservices.
- Cache misses.
- Cache response as fallback.
- Redis distributed lock.
- Redis for brute-force protection.

## 20.2 Rate Limiting
Question:
> User multiple times failed login kare to kaise restrict karoge?

Source:
- Redis
- Rate Limiting
- Account lock
- Captcha

Question:
> Rate limiting kaise use karoge?

---

# 21. OBSERVABILITY / PRODUCTION SUPPORT

## 21.1 Production Issue Method
Source interview answer:
1. Assess impact.
2. Check monitoring.
3. Identify root cause.
4. Mitigate.
5. Communicate.
6. RCA.

## 21.2 RCA
Question:
- What is RCA?
- How do you perform RCA for a production incident?

## 21.3 Memory Leak
- What is memory leak?
- How to identify in production?
- How to resolve?

Tools from source:
- Heap dump
- MAT
- VisualVM
- JProfiler

Check:
- Static collections
- Unclosed resources
- Cache growth

## 21.4 OOM vs Memory Leak
Question:
- Difference between OOM and memory leak.

## 21.5 Thread Dump
Question:
- What is a thread dump?
- How do you use it?
- `jstack <pid>` mentioned by source.

## 21.6 DB Connection Pool Exhaustion
Symptom:
```text
Cannot get JDBC Connection
```

Check:
- Hikari pool size
- Long-running queries
- Connection leak

Fix:
- Optimize query
- Increase pool when justified
- Close/release connections correctly

## 21.7 Tracing
- Zipkin server kya karta hai?
- Distributed tracing.
- Network/service hop analysis.
- Source also mentions Jaeger.

---

# 22. GIT

Questions:
- Git fetch vs Git pull.
- Merge conflict.
- Two developers pushing same branch.
- How to resolve conflicts?
- Typical pull → resolve → test → commit → push flow.

---

# 23. REACTIVE / WEBFLUX

## 23.1 Mono
- `Mono.zip` with multiple Mono.
- Combining independent async values.

Question:
> `Mono.zip` kaise use karte ho multiple Mono ke saath?

## 23.2 Reactive Questions
- What is reactive programming?
- When would you use WebFlux?
- Blocking vs non-blocking.
- Backpressure basics.

Source only lightly covers this area, so keep it secondary.

---

# 24. FRONTEND / REACT / JAVASCRIPT

Source contains a separate React-heavy interview list. For a Java backend role this is lower priority unless your role expects full-stack work.

Questions:
- Why React?
- Context API.
- React hooks.
- Virtual DOM.
- Real DOM vs Virtual DOM.
- Diffing algorithm.
- Prop drilling.
- BrowserRouter.
- Local vs global state.
- localStorage vs sessionStorage.
- Event delegation / propagation / bubbling / capturing.
- Vite.
- Babel.
- Lighthouse.
- Chrome DevTools.
- Responsive UI.
- HTML vs HTML5.
- Semantic tags.
- Flexbox.
- API call from frontend to backend.
- Frontend debugging.
- White screen / blank screen.
- Infinite loop.
- Frontend performance.
- UI vs UX.
- Reverse string in JavaScript.
- Prime number in JavaScript.
- `npm run dev` internal flow.
- Docker frontend/backend different ports.

---

# 25. MISCELLANEOUS TECHNICAL

- Externalization.
- Spring Batch.
- CAP theorem.
- Middleware.
- Context API.
- High throughput meaning.
- Bottleneck meaning.
- Vertical vs horizontal scaling.
- Fargate.
- EBS.
- CloudTrail.
- Function vs procedure in PostgreSQL.
- `ObjectMapper`.
- JSON/XML content negotiation.
- Composite index / composite key.
- Scheduled jobs.
- Scheduler executing multiple times across instances.

---

# 26. BEHAVIORAL / MANAGERIAL

## Common Questions
- Why are you switching?
- Notice period?
- Salary expectation?
- Tell me about a failure.
- Tell me about a challenging project.
- Production incident you handled.
- How did you handle a difficult situation?
- Team handling.
- Cross-functional teams.
- How do you communicate during production incidents?

## Failure Answer Theme in Source
Situation:
- Underestimated feature effort.

Task:
- Deliver in committed timeline.

Action:
- Focused only on coding effort and underestimated testing/deployment complexity.

Use this as a structure, but answer in your own real experience.

---

# 27. DEDUPLICATED “MUST PRACTICE” CODING LIST

The source repeats several coding patterns. Practice these until you can write them without help:

### Streams
1. Employee by ID.
2. Highest salary in each department.
3. Top 2 employees per department.
4. 2nd / 3rd / Nth highest salary.
5. Group words by length.
6. Group words by first character.
7. Count character frequency.
8. First non-repeating character.
9. Duplicate numbers.
10. Top 3 frequent numbers.
11. Sum even numbers.
12. Anagram grouping.
13. Sort using comparator.
14. Merge arrays using streams.
15. Filter and map to names.

### Strings
16. Reverse string.
17. Palindrome.
18. String compression.
19. Remove adjacent duplicates.
20. Balanced brackets.
21. Longest substring with K distinct.
22. First non-repeating char.
23. Largest/second-largest word.

### Arrays / DSA
24. Sort 0/1.
25. Two-sum.
26. Merge intervals.
27. Subarray sum = target.
28. Best time to buy/sell stock.
29. Largest number from array.
30. Longest equal 0/1 subarray.
31. Missing number/digit.
32. Sort 3-digit numbers by middle digit.

---

# 28. DEDUPLICATED “MUST KNOW” INTERVIEW QUESTIONS

## Core Java
- HashMap internally kaise work karta hai?
- Hash collision kya hai?
- equals/hashCode contract?
- ConcurrentHashMap vs synchronizedMap?
- Fail-fast vs fail-safe?
- Immutable class?
- Optional?
- Java 8 features?
- Java 17 features?
- Java 21 features?
- Virtual threads?
- ExecutorService?
- AtomicInteger?
- Thread dump?
- Deadlock?

## Spring
- IoC vs DI?
- Bean lifecycle?
- Bean scope?
- `@Component/@Service/@Repository` difference?
- `@Bean`?
- `@Profile` vs `@Conditional`?
- `@Value` vs `@ConfigurationProperties`?
- Spring Boot startup flow?
- Request flow?
- AOP?
- `@Transactional`?
- Transaction propagation?
- Checked vs runtime rollback?
- Multiple DB configuration?

## REST/Security
- `@Valid` vs `@Validated`?
- Validation groups?
- `@RestControllerAdvice`?
- REST status codes?
- Swagger vs Postman?
- Spring Security authentication flow?
- JWT advantages/disadvantages?
- Rate limiting?
- Brute-force protection?

## JPA/DB
- Lazy vs eager?
- Optimistic vs pessimistic lock?
- `@Version`?
- Normalization?
- ACID?
- Index types?
- Composite index?
- Explain plan?
- Connection pooling?
- 2nd/3rd/Nth salary queries?
- Department count / highest salary / duplicates?

## Kafka
- Topic vs partition?
- Consumer group?
- Offset?
- ACK?
- ISR?
- Replication?
- Rebalance?
- Ordering?
- Idempotency?
- DLT?
- Retry?
- Consumer crash?
- Lag?
- Throughput?
- Kafka vs RabbitMQ?
- Exactly once?

## Microservices
- API Gateway?
- Service Discovery?
- Feign vs REST client?
- Sync vs async?
- Circuit breaker?
- Saga?
- Outbox?
- Retry?
- Idempotency?
- Distributed locking?
- Service-down handling?

## AWS / DevOps
- EC2 vs Lambda?
- ECS/EKS/Fargate/ECR?
- ALB?
- Route 53?
- CloudFront?
- IAM User vs Role?
- CloudWatch vs CloudTrail?
- Auto Scaling?
- Blue-Green / Rolling / Canary?
- Docker daily use?
- CI/CD flow?
- ECS rollback?
- Memory leak production troubleshooting?

---

# 29. SOURCE CLEAN-UP NOTES

The original file contains:
- Repeated questions with different code variants.
- Some incomplete code.
- Typos such as `subString`, `CompleteableFuture`, `@Validate`, etc.
- Some contradictory or questionable snippets.
- Interview notes mixed with personal/contact information and unrelated lines.
- Repeated architecture diagrams.

For study, focus on the **deduplicated question themes** above rather than memorizing every original snippet.

## Recommended preparation order
```text
1. Core Java
2. Collections + HashMap
3. Stream API
4. Coding/DSA
5. Spring Core + Boot internals
6. REST + Validation + Exception handling
7. JPA + Transactions
8. SQL
9. Kafka
10. Microservices
11. Multithreading + CompletableFuture
12. Security/JWT
13. AWS
14. Docker + CI/CD
15. Production troubleshooting
16. Design Patterns + SOLID
17. Java 17/21 deep dive
18. WebFlux/React/Git
```

## Final interview strategy
For every important topic, prepare answers in this sequence:

**What is it? → Why use it? → How it works internally → Example → Alternatives → Problems/Pitfalls → Real project usage.**
