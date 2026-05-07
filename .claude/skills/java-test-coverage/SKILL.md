---
name: java-test-coverage
description: > 
    Use this skill whenever the user wants to analyze Java code for test coverage gaps find untested scenarios, or get recommendations on what tests to write next
Trigger on phrases like: test coverage, what are tests required, check tests.
Stack: Spring Boot, Maven/Gradle, JUnit 5, Mockito.
---
# Java Test Coverage Skill

Helps the developer find uncovered scripts in Java code and offers specific tests on JUnit 5 + Mockito.

## Analysis Process
### 1. Examine the Code

When a user shares a Java class (or several), analyze:

- **Public Methods** — each should have at least a basic happy path test
- **Branching** — each if/else, switch, or ternary operator should have a separate test case
- **Boundary Conditions** — null, empty collections, 0, negative numbers, maximum values
- **Exceptions** — each throw should be covered by a negative test
- **Spring Specifics** — @Transactional, @Cacheable, and security annotations require special attention
- **Dependencies** — all @Autowired/constructor dependencies are candidates for mocking
    
### 2. Review existing tests (if any)

Compare the test file with the production code and find:
- Methods without a single test
- If/else branches that are not called by any test
- Missing negative scenarios (when only a happy path exists)
- Unchecked exceptions

### 3. Generate a structured report

Response format:
```
## Coverage analysis: [ClassName]
### Covered (if existing tests exist)
- method + scenario

### Not covered
- method `foo()` - case [X] not tested
- method `bar()` - no test for exception [Y]
- branch `if (user == null)` in method `baz()` - not covered

### Recommended tests (priority: high → low)
[list with brief description of each test]
```

Then — **write the tests** (see below).
## Test Writing Style

### Basic Rules

- **Framework**: JUnit 5 (`@Test`, `@ExtendWith`, `@BeforeEach`)
- **Mocks**: Mockito (`@Mock`, `@InjectMocks`, `when().thenReturn()`, `verify()`)
- **Naming**: `methodName_scenario_expectedResult` or `should_expectedBehavior_when_condition`
- **Structure of Each Test**: AAA (Arrange / Act / Assert) with blank lines between blocks
- **Assertions**: standard JUnit 5 ones (`assertEquals`, `assertThrows`, `assertNull`, etc.)
---

### Unit test template for Spring service

```java
@ExtendWith(MockitoExtension.class)
class UserServiceTest {
 
    @Mock
    private UserRepository userRepository;
 
    @InjectMocks
    private UserService userService;
 
    @Test
    void findById_existingUser_returnsUser() {
        // Arrange
        User user = new User(1L, "Alice");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
 
        // Act
        User result = userService.findById(1L);
 
        // Assert
        assertEquals("Alice", result.getName());
        verify(userRepository).findById(1L);
    }
 
    @Test
    void findById_userNotFound_throwsException() {
        // Arrange
        when(userRepository.findById(99L)).thenReturn(Optional.empty());
 
        // Act & Assert
        assertThrows(UserNotFoundException.class, () -> userService.findById(99L));
    }
}
```
---

### Template for Parameterized Tests

Use `@ParameterizedTest` when the same logic is tested on different inputs:
```java
@ParameterizedTest
@ValueSource(strings = {"", " ", "  "})
void validate_blankName_throwsException(String name) {
    assertThrows(IllegalArgumentException.class, () -> userService.validate(name));
}
```
---

### Mockito — Common Patterns

| Problem | Code |
|--------|-----|
| Return a value | `when(mock.method(arg)).thenReturn(value)` |
| Throw an exception | `when(mock.method(arg)).thenThrow(new RuntimeException())` |
| Verify a call | `verify(mock).method(expectedArg)` |
| Verify it wasn't called | `verify(mock, never()).method(any())` |
| Capture an argument | `ArgumentCaptor<Foo> captor = ArgumentCaptor.forClass(Foo.class)` |
| Mock a void method | `doNothing().when(mock).voidMethod()` |

---

## Coverage Priorities
When you can't cover everything at once, recommend covering them in this order:

1. **Business Logic** — methods with conditions and calculations
2. **Negative Paths** — null inputs, invalid data, exceptions
3. **Boundary Conditions** — empty lists, extreme numbers
4. **Integrations** — calls to repositories, external services
5. **Trivial Getters/Setters** — low priority, usually not needed
6. 
---

## Spring Boot specifics

- `@SpringBootTest` — only for real integration tests, not unit tests
- `@WebMvcTest` — for testing controllers without raising the entire context
- `@DataJpaTest` — for testing repositories with H2 in-memory
- For `@Transactional` methods — mention that transactionality isn't tested in unit tests; an integration test is needed
---

## What not to do

- Don't write tests that only test mocks (pointless)
- Don't use `@SpringBootTest` where `@ExtendWith(MockitoExtension.class)` is sufficient
- Don't test private methods directly — test through the public API
- Don't make tests interdependent