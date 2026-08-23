# Expense Tracker

A simple **Expense Tracker web application** built using Java and Spring Boot.

The application allows users to add, view, edit, and delete expenses while storing the data in a MySQL database.

## 🚀 Features

- Add a new expense
- View all expenses
- Calculate total expenses
- Edit an existing expense
- Delete an expense
- Store expense data in MySQL
- Server-side rendering using Spring MVC and Thymeleaf
- JPA/Hibernate for database interaction

## 🛠️ Technologies Used

- Java 21
- Spring Boot 3.3.2
- Spring MVC
- Spring Data JPA
- Hibernate
- MySQL
- Thymeleaf
- Maven
- Git & GitHub

## 🏗️ Project Structure

```text
Expense-Tracker/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── barbighaiya/
│       │           └── expensetracker/
│       │               ├── controller/
│       │               ├── service/
│       │               ├── repository/
│       │               └── model/
│       │
│       └── resources/
│           ├── templates/
│           └── application.properties
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
🔄 Application Flow
Browser
   ↓
Controller
   ↓
Service
   ↓
Repository
   ↓
JPA / Hibernate
   ↓
MySQL Database
📌 CRUD Operations
Operation	Description
Create	Add a new expense
Read	View all expenses
Update	Edit an existing expense
Delete	Delete an expense
📌 Main Endpoints
HTTP Method	Endpoint	Purpose
GET	/	View all expenses
GET	/addExpense	Display add expense form
POST	/saveExpense	Save a new expense
GET	/editExpense/{id}	Display edit expense form
POST	/updateExpense/{id}	Update an existing expense
GET	/deleteExpense/{id}	Delete an expense
➕ Add Expense

Users can enter:

Description
Amount

The form data is submitted to the backend and stored in the MySQL database.

👀 View Expenses

The application retrieves all expenses from the database and displays them on the home page.

The application also calculates and displays the total amount of all expenses.

✏️ Edit Expense

Users can select an existing expense and modify:

Description
Amount

The updated information is then saved to the database.

🗑️ Delete Expense

Users can delete an expense using its ID.

The corresponding record is removed from the MySQL database.

🗄️ Database

This project uses MySQL as the database.

Database Name
Suruchi
Main Table
expense

The table is managed automatically by JPA/Hibernate.

⚙️ Database Configuration

The application uses environment variables for the MySQL username and password.

Example application.properties:

spring.application.name=expensetracker

spring.datasource.url=jdbc:mysql://localhost:3306/Suruchi
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update

Database credentials are stored as environment variables and are not included directly in the source code.

🔐 Environment Variables

Set the following environment variables on your local machine:

DB_USERNAME=root
DB_PASSWORD=your_mysql_password

For Windows Command Prompt:

setx DB_USERNAME "root"
setx DB_PASSWORD "your_mysql_password"

After using setx, restart your IDE or terminal so the new environment variables are available.

▶️ How to Run
1. Clone the Repository
git clone https://github.com/suruchi574/Expense-Tracker.git
2. Open the Project

Open the project in an IDE such as:

Eclipse
IntelliJ IDEA
VS Code
3. Configure MySQL

Make sure MySQL is installed and running.

Create the database:

CREATE DATABASE Suruchi;
4. Configure Environment Variables

Set your MySQL credentials:

DB_USERNAME=root
DB_PASSWORD=your_mysql_password
5. Run the Application

Using Maven:

./mvnw spring-boot:run

On Windows:

mvnw.cmd spring-boot:run

You can also run the main Spring Boot application from your IDE.

6. Open the Application

Open your browser and visit:

http://localhost:8080/
🧪 Verify Database Data

After adding an expense, you can verify the data directly in MySQL.

USE Suruchi;

SELECT * FROM expense;
🧩 Architecture

The application follows a layered architecture.

Controller Layer

Handles HTTP requests and returns views.

ExpenseController
Service Layer

Contains the business logic and communicates with the repository.

ExpenseService
Repository Layer

Communicates with the database using Spring Data JPA.

ExpenseRepository
Model Layer

Contains the entity representing the database table.

Expense
🔗 Request Flow
Saving an Expense
User submits form
       ↓
POST /saveExpense
       ↓
ExpenseController
       ↓
ExpenseService
       ↓
ExpenseRepository
       ↓
JPA / Hibernate
       ↓
MySQL
Updating an Expense
User clicks Edit
       ↓
GET /editExpense/{id}
       ↓
ExpenseController
       ↓
ExpenseService
       ↓
MySQL
       ↓
Display existing data
       ↓
User edits data
       ↓
POST /updateExpense/{id}
       ↓
ExpenseService
       ↓
MySQL
Deleting an Expense
User clicks Delete
       ↓
GET /deleteExpense/{id}
       ↓
ExpenseController
       ↓
ExpenseService
       ↓
ExpenseRepository
       ↓
MySQL
📚 What I Learned

Through this project, I practiced:

Java backend development
Spring Boot application development
Spring MVC
Dependency Injection
Layered architecture
CRUD operations
Spring Data JPA
Hibernate ORM
MySQL database integration
Entity mapping
Thymeleaf
Form handling
@ModelAttribute
@PathVariable
@Controller
@Service
@Repository
Git
GitHub
Maven
Environment variables
🔮 Future Improvements
Add expense categories
Add expense dates
Add monthly expense filtering
Add authentication and user accounts
Add REST APIs
Test REST APIs using Postman
Add input validation
Add exception handling
Add pagination
Add charts and expense statistics
Add search and filtering
Deploy the application to the cloud
👩‍💻 Author

Suruchi Kumari

Java Backend Developer | Java | Spring Boot | REST APIs | SQL
