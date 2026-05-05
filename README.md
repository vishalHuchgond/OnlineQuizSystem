# Online Examination System 🎓

A professional Java Swing-based desktop application for conducting and managing online quizzes with an Oracle Database backend.

## 🚀 Key Features

### 👨‍🎓 Student Portal
- **Secure Registration**: Register with Name and Roll Number.
- **Smart Navigation**: Move between questions with "Previous" and "Next" buttons.
- **Answer Persistence**: Remembers selected options during navigation.
- **Real-time Tracker**: Live timer and "Attempted Questions" counter.
- **Auto-Submit**: Automatically finishes the exam when time expires.
- **Professional Results**: Instant, clean completion summary with total score.

### 👨‍💼 Admin Dashboard
- **Dynamic Login**: Persistent administrator accounts stored in the database.
- **Question Bank Management**: 
    - Full CRUD (Create, Read, Update, Delete) operations.
    - Sequential "S.No" display for better organization.
    - Set custom marks per question.
- **Student Analytics**: View all student results with names and scores in a single table.

## 🛠 Technology Stack
- **Frontend**: Java Swing (GUI)
- **Backend**: Java (JDBC)
- **Database**: Oracle Database
- **Architecture**: DAO (Data Access Object) Pattern

## 📊 Database Schema
- `QUESTIONS`: Stores quiz questions, options, correct answers, and marks.
- `STUDENTS`: Tracks registered student names and roll numbers.
- `ADMINS`: Stores administrator names and employee IDs.
- `RESULTS`: Stores exam scores linked to student roll numbers.

## ⚙️ Setup Instructions
1. **Oracle JDBC Driver**: Ensure `ojdbc.jar` is in your project classpath (lib folder).
2. **Database Initialization**: Run `Database.SetupDB` to create all necessary tables.
3. **Application Entry**: Run `Main.Main` to launch the login portal.

## 📝 Short Overview
- **Student**: Enter details -> Take Quiz -> Get Results.
- **Admin**: Sign in (any name/ID) -> Manage Questions -> View Rankings.

---
*Developed with focus on UI aesthetics and professional UX.*
