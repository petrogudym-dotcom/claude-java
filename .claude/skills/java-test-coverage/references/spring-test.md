## Spring Boot specifics

- `@SpringBootTest` — only for real integration tests, not unit tests
- `@WebMvcTest` — for testing controllers without raising the entire context
- `@DataJpaTest` — for testing repositories with H2 in-memory
- For `@Transactional` methods — mention that transactionality isn't tested in unit tests; an integration test is needed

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