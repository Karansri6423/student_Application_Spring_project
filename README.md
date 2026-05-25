# 🎓 Student Management REST API

A simple and powerful **Student Management System REST API** built using **Spring Boot**, **Hibernate**, and **MySQL**.  
This project performs CRUD operations on student records and demonstrates REST API development using layered architecture.

---

# 🚀 Features

✅ Student Registration  
✅ Student Login Authentication  
✅ Fetch All Students  
✅ Fetch Student By ID  
✅ Fetch Student By Name  
✅ Update Student Details  
✅ Delete Student By ID  
✅ Fetch Topper Student  
✅ Fetch Second Topper Student  

---

# 🛠️ Technologies Used

- Java
- Spring Boot
- Hibernate
- REST API
- MySQL
- Maven
- Eclipse IDE

---

# 📂 Project Structure

```text
src/main/java
│
├── Controller
│   └── SController.java
│
├── Service
│   └── SService.java
│
├── DAO
│   └── SDao.java
│
├── Entity
│   └── student.java
│
└── Main Application
    └── StudentApplication.java
```

---

# 📘 Entity Fields

| Field      | Type   |
| ---------- | ------ |
| id         | int    |
| name       | String |
| course     | String |
| city       | String |
| percentage | float  |
| username   | String |
| password   | String |


---

# ⚙️ API Endpoints

---

## ➤ Register Student

```http
POST /Register
```

### Sample JSON

```json
{
  "id": 1,
  "name": "Karan Khabale",
  "course": "Java Full Stack",
  "city": "Pune",
  "percentage": 85.5,
  "username": "karan64",
  "password": "karan123"
}
```

---

## ➤ Student Login

```http
GET /Login/{username}/{password}
```

### Example

```http
GET /Login/karan64/karan123
```

---

## ➤ Get All Students

```http
GET /getAllStudent
```

---

## ➤ Get Student By ID

```http
GET /getAllStudenrByID/{id}
```

### Example

```http
GET /getAllStudenrByID/1
```

---

## ➤ Get Student By Name

```http
GET /getstudentByname/{name}
```

### Example

```http
GET /getstudentByname/Karan Khabale
```

---

## ➤ Update Student

```http
PUT /updateStudent
```

### Sample JSON

```json
{
  "id": 1,
  "name": "Karan Khabale",
  "course": "AI & ML",
  "city": "Pune",
  "percentage": 91.2,
  "username": "karan64",
  "password": "karan123"
}
```

---

## ➤ Delete Student By ID

```http
DELETE /Deletestudent/{id}
```

### Example

```http
DELETE /Deletestudent/1
```

---

## ➤ Get Topper Student

```http
GET /getTopperstudent
```

---

## ➤ Get Second Topper Student

```http
GET /getSecondTopper
```

---

# 🗄️ Database Configuration

Update your `application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# ▶️ How To Run

1. Clone the repository

```bash
git clone <repository-link>
```

2. Open project in Eclipse or STS

3. Configure MySQL database

4. Run the Spring Boot application

5. Test APIs using:
   - Postman
   - Browser
   - Swagger

---

# 📌 Learning Outcomes

- Spring Boot REST APIs
- Hibernate ORM
- CRUD Operations
- Login Authentication
- Stream API
- Layered Architecture
- MySQL Integration
- RESTful Web Services

---

# 👨‍💻 Developer

Karan Khabale

---

# ⭐ If you like this project, give it a star on GitHub!
