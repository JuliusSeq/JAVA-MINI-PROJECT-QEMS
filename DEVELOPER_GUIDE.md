# QEMS Developer Guide

## Architecture Overview

### MVC Pattern
QEMS follows the Model-View-Controller architecture:

```
┌─────────────┐
│    View     │ ← User Interface (Swing Components)
│  (Frames)   │
└──────┬──────┘
       │
       ↓
┌─────────────┐
│ Controller  │ ← Business Logic (DAO Pattern)
│   (DAO)     │
└──────┬──────┘
       │
       ↓
┌─────────────┐
│   Model     │ ← Data Objects (POJOs)
│  (Entities) │
└──────┬──────┘
       │
       ↓
┌─────────────┐
│  Database   │ ← MySQL Database
│   (MySQL)   │
└─────────────┘
```

## Project Structure

### Package Organization

**database/**
- `DatabaseConnection.java` - Singleton pattern for DB connection

**models/**
- Plain Old Java Objects (POJOs)
- Represent database entities
- Getters and setters

**controllers/**
- Data Access Objects (DAO)
- CRUD operations
- Business logic

**views/** (in main/)
- UI components
- Event handlers
- User interactions

**utils/**
- Helper classes
- Utility functions
- Validation methods

## Design Patterns Used

### 1. Singleton Pattern
```java
public class DatabaseConnection {
    private static DatabaseConnection instance;
    
    private DatabaseConnection() {}
    
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
}
```

### 2. DAO Pattern
```java
public class StudentController {
    public Student getStudentById(int id) {
        // Database query logic
    }
    
    public boolean addStudent(Student student) {
        // Insert logic
    }
}
```

### 3. MVC Pattern
- **Model**: Student, Faculty, Course classes
- **View**: LoginFrame, AdminDashboard classes
- **Controller**: StudentController, FacultyController classes

## Database Layer

### Connection Management
```java
Connection conn = DatabaseConnection.getInstance().getConnection();
```

### Prepared Statements
Always use PreparedStatement to prevent SQL injection:
```java
String sql = "SELECT * FROM users WHERE email = ?";
PreparedStatement pstmt = conn.prepareStatement(sql);
pstmt.setString(1, email);
ResultSet rs = pstmt.executeQuery();
```

### Transaction Management
```java
try {
    conn.setAutoCommit(false);
    // Multiple operations
    conn.commit();
} catch (SQLException e) {
    conn.rollback();
}
```

## UI Development

### Creating Forms
```java
JPanel panel = new JPanel();
panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

JLabel label = UIUtils.createStyledLabel("Name:", UIUtils.NORMAL_FONT);
JTextField field = UIUtils.createStyledTextField(20);

panel.add(label);
panel.add(field);
```

### Button Actions
```java
JButton button = UIUtils.createStyledButton("Save", UIUtils.SUCCESS_COLOR);
button.addActionListener(e -> {
    // Handle button click
    handleSave();
});
```

### Table Display
```java
String[] columns = {"ID", "Name", "Email"};
DefaultTableModel model = new DefaultTableModel(columns, 0);
JTable table = new JTable(model);

// Add rows
model.addRow(new Object[]{1, "John", "john@email.com"});
```

## Security

### Password Hashing
```java
String hashedPassword = PasswordUtils.hashPassword(plainPassword);
boolean isValid = PasswordUtils.verifyPassword(plainPassword, hashedPassword);
```

### Input Validation
```java
if (!ValidationUtils.isValidEmail(email)) {
    UIUtils.showErrorMessage(this, "Invalid email!");
    return;
}
```

### SQL Injection Prevention
- Always use PreparedStatement
- Never concatenate user input in SQL
- Sanitize all inputs

## Adding New Features

### 1. Create Model Class
```java
public class NewEntity {
    private int id;
    private String name;
    // Getters and setters
}
```

### 2. Create Controller
```java
public class NewEntityController {
    private Connection connection;
    
    public boolean addEntity(NewEntity entity) {
        // Implementation
    }
}
```

### 3. Create View
```java
public class NewEntityFrame extends JFrame {
    private NewEntityController controller;
    
    public NewEntityFrame() {
        controller = new NewEntityController();
        initComponents();
    }
}
```

### 4. Update Database
```sql
CREATE TABLE new_entity (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100)
);
```

## Testing

### Unit Testing
```java
@Test
public void testUserLogin() {
    UserController controller = new UserController();
    User user = controller.login("test@email.com", "password");
    assertNotNull(user);
}
```

### Database Testing
- Use test database
- Create test data
- Clean up after tests

## Building & Deployment

### Compile
```bash
javac -d bin -cp lib/* src/**/*.java
```

### Create JAR
```bash
jar cvfe QEMS.jar main.SplashScreen -C bin .
```

### Run JAR
```bash
java -jar QEMS.jar
```

## Code Style Guidelines

### Naming Conventions
- Classes: PascalCase (StudentController)
- Methods: camelCase (getUserById)
- Variables: camelCase (studentName)
- Constants: UPPER_SNAKE_CASE (MAX_STUDENTS)

### Documentation
```java
/**
 * Retrieves student by ID
 * 
 * @param studentId The ID of the student
 * @return Student object or null
 */
public Student getStudentById(int studentId) {
    // Implementation
}
```

### Error Handling
```java
try {
    // Risky operation
} catch (SQLException e) {
    e.printStackTrace();
    UIUtils.showErrorMessage(this, "Database error occurred");
} finally {
    // Cleanup
}
```

## Performance Optimization

### Database
- Use indexes on frequently queried columns
- Limit result sets
- Use connection pooling

### UI
- Load data asynchronously
- Use SwingWorker for long operations
- Cache frequently accessed data

## Common Issues

### Memory Leaks
- Close ResultSet, Statement, Connection
- Remove listeners when disposing frames
- Clear large collections

### Thread Safety
- Use SwingUtilities.invokeLater() for UI updates
- Synchronize shared resources
- Avoid blocking EDT

## Contributing

1. Fork the repository
2. Create feature branch
3. Follow code style guidelines
4. Write tests
5. Submit pull request

## Resources

- [Java Swing Documentation](https://docs.oracle.com/javase/tutorial/uiswing/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [JDBC Tutorial](https://docs.oracle.com/javase/tutorial/jdbc/)

## License

MIT License - see LICENSE file
