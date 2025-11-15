# Quality Education Management System (QEMS) - Professional Edition

![Version](https://img.shields.io/badge/version-2.0-blue.svg)
![Java](https://img.shields.io/badge/Java-8%2B-orange.svg)
![MySQL](https://img.shields.io/badge/MySQL-8.0%2B-blue.svg)
![License](https://img.shields.io/badge/license-MIT-green.svg)

A comprehensive Java Swing-based desktop application for managing educational institutions with separate modules for Admin, Faculty, and Student roles.

## ✨ Features

### 🔐 Authentication
- **Splash Screen** with animated loading
- **User Registration** with role selection (Student/Faculty)
- **Login System** with email and password
- **Password Security** with strength indicator
- **Forgot Password** with security questions
- **Remember Me** functionality

### 👨‍💼 Admin Module
- Dashboard with statistics (Total Students, Faculty, Courses)
- Student Management (Add, Edit, Delete, Search)
- Faculty Management (Add, Edit, Delete, Search)
- Course Management (Assign faculty, Set capacity)
- Performance Reports Generation
- View Feedback from Students

### 👨‍🏫 Faculty Module
- View Personal Profile
- Manage Assigned Courses
- Update Student Performance/Grades
- View Student Feedback
- Course Analytics

### 👨‍🎓 Student Module
- View Personal Profile
- Browse Available Courses
- View Enrolled Courses
- Submit Feedback (1-5 star rating)
- View Performance Reports
- Check CGPA

## 🛠️ Technology Stack

- **Language**: Java (JDK 8 or higher)
- **GUI Framework**: Java Swing / AWT
- **Database**: MySQL 8.0+
- **Architecture**: MVC (Model-View-Controller)
- **Design Patterns**: Singleton, DAO
- **IDE Compatible**: IntelliJ IDEA, NetBeans, Eclipse

## 📋 Prerequisites

1. **Java Development Kit (JDK) 8 or higher**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   
2. **MySQL Server 8.0+**
   - Download from: https://dev.mysql.com/downloads/mysql/
   
3. **MySQL Connector/J (JDBC Driver)**
   - Included in `lib/` folder
   - Or download from: https://dev.mysql.com/downloads/connector/j/

## 🚀 Installation & Setup

### Step 1: Import Project in IntelliJ IDEA

1. Open IntelliJ IDEA
2. Click **File** → **New** → **Project from Existing Sources**
3. Select the `QEMS_Pro` folder
4. Choose **Import project from external model** → **Eclipse** or **Create from existing sources**
5. Click **Next** and **Finish**

### Step 2: Add MySQL Connector Library

1. Right-click on the project → **Open Module Settings** (F4)
2. Go to **Libraries** → Click **+** → **Java**
3. Navigate to `lib/mysql-connector-java-8.x.x.jar`
4. Click **OK**

Or if using Bash:
```bash
# Copy the MySQL connector to lib folder (if not present)
wget https://repo1.maven.org/maven2/mysql/mysql-connector-java/8.0.33/mysql-connector-java-8.0.33.jar -P lib/
```

### Step 3: Setup Database

1. Start MySQL Server
2. Open MySQL Workbench or Command Line
3. Execute the SQL script:

```bash
mysql -u root -p < sql/qems_db.sql
```

Or manually:
- Open `sql/qems_db.sql` in MySQL Workbench
- Execute the entire script

### Step 4: Configure Database Connection

Edit `resources/config/database.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/qems_db?useSSL=false&serverTimezone=UTC
db.username=root
db.password=your_mysql_password
```

### Step 5: Run the Application

**Option 1: Using IDE**
- Navigate to `src/main/SplashScreen.java`
- Right-click → **Run 'SplashScreen.main()'**

**Option 2: Using Command Line**
```bash
# On Windows
run.bat

# On Linux/Mac
chmod +x run.sh
./run.sh
```

**Option 3: Build JAR**
```bash
# Build runnable JAR
jar cvfe QEMS.jar main.SplashScreen -C src/ .
java -jar QEMS.jar
```

## 👤 Default Login Credentials

### Admin Account
- **Email**: admin@qems.edu
- **Password**: Admin@123

### Test Student Account (After registration)
- Register with role: STUDENT

### Test Faculty Account (After registration)
- Register with role: FACULTY

## 📁 Project Structure

```
QEMS_Pro/
├── src/
│   ├── database/
│   │   └── DatabaseConnection.java      # Singleton DB connection
│   ├── models/
│   │   ├── User.java                    # User model
│   │   ├── Student.java                 # Student model
│   │   ├── Faculty.java                 # Faculty model
│   │   ├── Course.java                  # Course model
│   │   ├── Feedback.java                # Feedback model
│   │   └── Performance.java             # Performance model
│   ├── controllers/
│   │   ├── UserController.java          # User DAO
│   │   ├── StudentController.java       # Student DAO
│   │   ├── FacultyController.java       # Faculty DAO
│   │   └── CourseController.java        # Course DAO
│   ├── views/
│   │   └── (Additional view components)
│   ├── utils/
│   │   ├── PasswordUtils.java           # Password hashing & validation
│   │   ├── ValidationUtils.java         # Input validation
│   │   └── UIUtils.java                 # UI helper methods
│   ├── reports/
│   │   └── (PDF report generators)
│   └── main/
│       ├── SplashScreen.java            # Entry point
│       ├── LoginFrame.java              # Login screen
│       ├── RegisterFrame.java           # Registration screen
│       ├── AdminDashboard.java          # Admin interface
│       ├── FacultyDashboard.java        # Faculty interface
│       └── StudentDashboard.java        # Student interface
├── sql/
│   └── qems_db.sql                      # Database schema
├── lib/
│   └── mysql-connector-java-8.x.x.jar   # JDBC driver
├── resources/
│   ├── images/                          # App icons & images
│   └── config/
│       └── database.properties          # DB configuration
├── docs/
│   ├── USER_GUIDE.md                    # User documentation
│   ├── DEVELOPER_GUIDE.md               # Developer guide
│   └── CHANGELOG.md                     # Version history
├── run.bat                              # Windows run script
├── run.sh                               # Linux/Mac run script
└── README.md                            # This file
```

## 🎨 UI Features

- **Modern Gradient Backgrounds**
- **Card-Based Layout**
- **Hover Effects on Buttons**
- **Password Visibility Toggle** (Eye icon)
- **Password Strength Meter**
- **Responsive Design**
- **Color-Coded Statistics**
- **Professional Typography** (Segoe UI)

## 📊 Database Schema

### Key Tables:
- `users` - User authentication
- `students` - Student details
- `faculty` - Faculty details
- `courses` - Course information
- `enrollments` - Course enrollments
- `performance` - Student grades
- `feedback` - Student feedback
- `activity_logs` - User activity tracking
- `notifications` - System notifications

## 🔧 Configuration

### Database Settings
Edit `resources/config/database.properties`:
- Database URL
- Username
- Password
- Connection pool settings

### Application Settings
- Theme colors in `utils/UIUtils.java`
- Validation rules in `utils/ValidationUtils.java`
- Security settings in `utils/PasswordUtils.java`

## 🐛 Troubleshooting

### Database Connection Issues
```
Error: Unable to connect to database
Solution: Check MySQL server is running and credentials in database.properties are correct
```

### JDBC Driver Not Found
```
Error: ClassNotFoundException: com.mysql.cj.jdbc.Driver
Solution: Ensure mysql-connector-java jar is added to project classpath
```

### Port Already in Use
```
Error: Port 3306 already in use
Solution: Change MySQL port or stop conflicting service
```

## 📚 Documentation

- **User Guide**: See `docs/USER_GUIDE.md`
- **Developer Guide**: See `docs/DEVELOPER_GUIDE.md`
- **API Documentation**: Generate using JavaDoc

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👥 Authors

- **Your Name** - Initial work - QEMS Development Team

## 🙏 Acknowledgments

- Java Swing Documentation
- MySQL Documentation
- MVC Architecture Best Practices

## 📧 Support

For support, email support@qems.edu or open an issue in the repository.

## 🔮 Future Enhancements

- [ ] Add JFreeChart for advanced analytics
- [ ] PDF Report Generation with iText
- [ ] Excel Export functionality
- [ ] Email notifications
- [ ] Dark/Light theme toggle
- [ ] Profile photo upload
- [ ] Attendance management
- [ ] Assignment submission module
- [ ] Online examination system
- [ ] Mobile app integration

---

**Version 2.0 Professional Edition** | **© 2024 QEMS** | **Empowering Education Through Technology**
