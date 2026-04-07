# Spring Workshop: 3-Tier Restaurant Architecture

This project is an interactive Spring Boot workshop designed to teach clean layered architecture and common enterprise pitfalls.

## Workshop Goal
You will complete 7 TODO exercises across the codebase:
- Entity vs DTO separation
- Repository + service layering
- Constructor Injection
- Request validation
- Global exception handling
- Stateful singleton pitfalls
- Proxy/transaction pitfalls
- Unit testing without Spring context

## Tech Stack
- Java 17+
- Spring Boot 3.x
- Gradle
- Spring Web, Spring Data JPA, Validation, H2, Actuator
- JUnit + Mockito

## Project Structure
- `entity` = database model (the Food in the kitchen)
- `dto` = API contract shown to users (the served plate)
- `repository` = data access (the Pantry)
- `service` = business rules (the Chef)
- `controller` = HTTP layer (the Waiter)
- `exception` = centralized error handling (the PR Manager)

## Before You Start
1. Ensure Java 17 or newer is installed:
   - `java -version`
2. Build and run tests once:
   - `./gradlew test`
3. Start the app:
   - `./gradlew bootRun`
4. Optional: open H2 console at `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:taskdb`
   - User: `sa`

---

## Suggested Exercise Order
Follow this sequence for best learning outcomes:
1. Exercise 4 (Constructor Injection)
2. Exercise 5 (Input Validation trigger)
3. Exercise 1 (DTO Validation rules)
4. Exercise 6 (Global Exception Handling)
5. Exercise 7 (Pure unit test with Mockito)
6. Exercise 2 (Stateful Singleton trap)
7. Exercise 3 (Proxy Bypass trap)

---

## Exercise Guide

### Exercise 1: Validation Annotations in DTO
**File:** `src/main/java/com/example/springworkshop/dto/TaskDTO.java`

**TODO:** Add validation annotations to `title` and `description`.
- Add `@NotBlank`
- Add `@Size(max = ...)`

**Why it matters:** DTO validation protects API boundaries before invalid data reaches business logic.

**Checkpoint:** Invalid title/description should fail request validation (after Exercise 5 is also done).

---

### Exercise 2: Stateful Singleton Trap
**File:** `src/main/java/com/example/springworkshop/service/TaskServiceImpl.java`

**TODO:** Remove/refactor the mutable class-level state:
- `private int itemsProcessed = 0;`

**Why it matters:** Spring services are singletons by default. Shared mutable state can cause race conditions under concurrent requests.

**Hint:** Keep services stateless. If metrics are needed, use thread-safe monitoring tools (e.g., Micrometer/Actuator counters).

**Checkpoint:** Service methods should no longer mutate shared class fields.

---

### Exercise 3: Proxy Bypass Trap (`@Transactional` self-invocation)
**File:** `src/main/java/com/example/springworkshop/service/TaskServiceImpl.java`

**TODO:** Fix the pattern where one method in the same class directly calls another `@Transactional` method.

**Why it matters:** Internal method calls bypass the Spring proxy, so transactional behavior may not be applied.

**Hint options:**
- Move transactional logic to another Spring-managed bean and call that bean.
- Or redesign boundaries so external proxy invocation is used.

**Checkpoint:** Transactional method should be invoked through a proxy-enabled boundary.

---

### Exercise 4: Constructor Injection in Controller
**File:** `src/main/java/com/example/springworkshop/controller/TaskController.java`

**TODO:** Complete constructor injection assignment.

**Why it matters:** Constructor Injection makes dependencies explicit and improves testability.

**Checkpoint:** Controller should use injected `TaskService` without null dependency issues.

---

### Exercise 5: Enable Input Validation in POST
**File:** `src/main/java/com/example/springworkshop/controller/TaskController.java`

**TODO:** Add `@Valid` to the POST method parameter before `@RequestBody`.

**Why it matters:** Without `@Valid`, DTO annotations are ignored and invalid payloads may pass through.

**Checkpoint:** Invalid payload returns a 400 response once validation and exception handling are complete.

---

### Exercise 6: Global Exception Handling
**File:** `src/main/java/com/example/springworkshop/exception/GlobalExceptionHandler.java`

**TODO:** Implement `@ExceptionHandler` methods to return polite JSON errors for:
- Not found (404), e.g., `TaskNotFoundException`
- Bad request (400), e.g., validation/input exceptions

**Why it matters:** Centralized exception handling keeps controllers clean and API errors consistent.

**Checkpoint:** API returns structured JSON error responses with appropriate status codes.

---

### Exercise 7: Testing Without Spring Context
**File:** `src/test/java/com/example/springworkshop/service/TaskServiceTest.java`

**TODO:** Write a pure unit test using:
- JUnit
- `Mockito.mock()`

Avoid:
- `@SpringBootTest`

**Why it matters:** Fast, isolated tests are possible when constructor injection and clean interfaces are used.

**Checkpoint:** Service logic is tested with mocked `TaskRepository` and assertions on DTO mapping behavior.

---

## How to Validate Your Progress
Run these after each exercise:
1. Compile and test:
   - `./gradlew test`
2. Run app:
   - `./gradlew bootRun`
3. Manual API checks (example):
   - Create task:
     - `curl -X POST http://localhost:8080/api/tasks -H "Content-Type: application/json" -d '{"title":"Demo","description":"Learn Spring","completed":false}'`
   - Fetch all:
     - `curl http://localhost:8080/api/tasks`

## Workshop Completion Checklist
- [ ] DTO has proper validation rules
- [ ] Controller constructor injection is complete
- [ ] POST endpoint uses `@Valid`
- [ ] Global exception handler returns consistent JSON errors
- [ ] Service is stateless (no shared mutable counters)
- [ ] Transactional design avoids self-invocation proxy bypass
- [ ] Unit tests run with pure JUnit + Mockito mocks

## Next Step (Optional)
After finishing all TODOs, consider adding:
- pagination for `GET /api/tasks`
- PATCH endpoint for partial updates
- integration tests for controller error responses
