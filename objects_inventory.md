# Objects Used in Online Exam System

## Java Core Objects

### Collections Framework
- `ArrayList<Question>`: Stores collection of questions
- `HashMap<Integer, String>`: Maps question indices to student answers

### JDBC Objects
- `Connection`: Database connection interface
- `Statement`: Executes SQL statements
- `PreparedStatement`: Pre-compiled SQL statements with parameters
- `ResultSet`: Holds query results from database
- `DriverManager`: Manages JDBC drivers

### Swing GUI Objects
- `JFrame`: Main application windows (LoginFrame, ExamFrame, ResultFrame)
- `JPanel`: Container panels for layout management
- `JLabel`: Text display components
- `JTextField`: Input fields for user data
- `JButton`: Interactive buttons
- `JRadioButton`: Multiple choice options
- `ButtonGroup`: Groups radio buttons for single selection
- `JOptionPane`: Dialog boxes for messages/errors

### AWT Layout Objects
- `GridBagLayout`: Precise component positioning
- `GridBagConstraints`: Layout constraints for GridBagLayout
- `BoxLayout`: Vertical/horizontal component arrangement
- `Insets`: Padding/margin specifications
- `Dimension`: Size specifications
- `Font`: Text styling

### Threading Objects
- `Thread`: Background timer execution
- `Runnable`: Timer task interface (implicit)

### Exception Objects
- `SQLException`: Database operation errors
- `ClassNotFoundException`: Missing JDBC driver
- `Exception`: General exception handling

## Custom Objects (Project-Specific)

### Data Models
- `Question`: Represents exam questions with all properties
- `String`: Used extensively for text data (names, questions, answers)
- `int`: Numeric values (IDs, scores, marks, counters)

### Database Access Objects
- `QuestionDAO`: Question database operations
- `StudentDAO`: Student registration operations
- `ResultDAO`: Results storage operations
- `DBConnection`: Database connection management

### GUI Components
- `LoginFrame`: Login window instance
- `ExamFrame`: Exam interface instance
- `ResultFrame`: Results display instance

### Utility Objects
- `ExamTimer`: Timer thread instance
- `ResultCalculator`: Score calculation logic

## Object Relationships & Usage

### Object Creation Flow
1. **Main.java**: Creates DBConnection and LoginFrame instances
2. **LoginFrame**: Creates JTextField, JButton, JPanel instances
3. **ExamFrame**: Creates JRadioButton, ButtonGroup, ExamTimer instances
4. **QuestionDAO**: Creates PreparedStatement, ResultSet, Question instances
5. **ResultFrame**: Creates ResultDAO instance

### Object Lifecycle
- **Singleton Objects**: DBConnection (static methods)
- **Short-lived**: Database connections (try-with-resources)
- **Persistent**: GUI windows (until explicitly closed)
- **Thread-based**: ExamTimer (background execution)

### Memory Management
- **Automatic Cleanup**: Try-with-resources for JDBC objects
- **Manual Management**: GUI components managed by Swing
- **Thread Management**: Timer thread runs until completion

## Key Object Interactions

### Database Layer
```
DBConnection → Connection → PreparedStatement → ResultSet → Question objects
```

### GUI Layer
```
JFrame → JPanel → LayoutManager → Component constraints → Event listeners
```

### Business Logic
```
QuestionDAO → ArrayList<Question> → ExamFrame → ButtonGroup → ResultCalculator → ResultDAO
```

### Timer System
```
ExamTimer (Thread) → JLabel updates → Time-based events → Exam completion
```

## Object Design Patterns

### Factory Pattern
- DAO classes create model objects from database data

### Builder Pattern
- Question constructor builds complete question objects

### Observer Pattern
- Timer updates GUI components
- Event listeners respond to user actions

### Data Access Pattern
- DAO classes encapsulate database operations
- Clean separation between data and business logic

---

This comprehensive object inventory shows how the Online Exam System uses various Java objects to create a complete, functional application with proper separation of concerns and efficient resource management.</content>
<parameter name="filePath">d:\Web-Dev\OnlineExamSystem\objects_used.txt