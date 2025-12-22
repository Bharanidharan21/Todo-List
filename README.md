# 📝 Todo List Application (Spring Boot)

A simple **Todo List REST API** built using **Spring Boot**.
This application allows users to create, update, view, and delete todo tasks using RESTful endpoints.

---

## 🚀 Features

* Create a new Todo
* View all Todos
* View Todo by ID
* Update an existing Todo
* Delete a Todo
* RESTful API design
* Clean layered architecture (Controller, Service)

---

## 🛠️ Tech Stack

* **Java**
* **Spring Boot**
* **Spring Web**
* **Spring Data JPA**
* **Hibernate**
* **MySQL / H2 Database**
* **Maven**

---

## 📂 Project Structure

```
todo-list
│
├── controller
│   └── TodoController.java
│
├── service
│   └── TodoService.java
│
├── entity
│   └── Todo.java
│
├── repository
│   └── TodoRepository.java
│
└── TodoListApplication.java
```

---

## 🔗 API Endpoints

### ➤ Get All Todos

```
GET /todos
```

### ➤ Get Todo by ID

```
GET /todos/{id}
```

### ➤ Create a Todo

```
POST /todos
```

**Request Body**

```json
{
  "title": "Learn Spring Boot",
  "description": "Build a Todo application",
  "completed": false
}
```

### ➤ Update a Todo

```
PUT /todos
```

**Request Body**

```json
{
  "id": 1,
  "title": "Learn Spring Boot",
  "description": "Updated description",
  "completed": true
}
```

### ➤ Delete a Todo

```
DELETE /todos/{id}
```

---

## ⚙️ How to Run the Project

1. Clone the repository

   ```bash
   git clone https://github.com/Bharanidharan21/todo-list.git
   ```

2. Navigate to the project folder

   ```bash
   cd todo-list
   ```

3. Run the application

   ```bash
   mvn spring-boot:run
   ```

4. Application will start at:

   ```
   http://localhost:8080
   ```

---

## 🧪 Testing the API

You can test the APIs using:

* **Postman**
* **cURL**
* **Swagger (if added)**

---

## 📌 Future Enhancements

* Add validation using `@Valid`
* Implement pagination & sorting
* Add JWT authentication
* Create frontend using React or Angular
* Add Swagger/OpenAPI documentation

---

## 👤 Author
**BharaniDharan**

Backend Developer | Java | Spring Boot


