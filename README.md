# Vue.js 3 + Spring Boot 3 Items CRUD Application

A full-stack CRUD application demonstrating modern web development with Vue.js 3 frontend and Spring Boot 3 backend.

## Features

- **Create** - Add new items with title and description
- **Read** - View all items in a table or individual item details
- **Update** - Edit existing items
- **Delete** - Remove items with confirmation dialog

## Tech Stack

### Backend
- **Java 17**
- **Spring Boot 3.2**
- **Spring Data JPA**
- **H2 Database** (dev) / **MySQL** (prod)
- **Lombok** for boilerplate reduction
- **Maven** build tool

### Frontend
- **Vue.js 3** with Composition API support
- **Vue Router 4** for SPA navigation
- **Axios** for HTTP requests
- **Bootstrap 5** for responsive UI
- **SweetAlert2** for beautiful alerts
- **Vite** for fast development

## Prerequisites

- Java 17 or higher
- Node.js 18 or higher
- npm 9 or higher
- Maven 3.8+ (or use included Maven Wrapper)

## Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd Project_VueSpringBootItemsCRUD
```

### 2. Start the Backend
```bash
cd backend

# Using Maven Wrapper (recommended)
./mvnw spring-boot:run

# Or using installed Maven
mvn spring-boot:run
```
Backend will start at: `http://localhost:8080`

### 3. Start the Frontend
```bash
cd frontend

# Install dependencies
npm install

# Start development server
npm run dev
```
Frontend will start at: `http://localhost:3000`

### 4. Access the Application
Open your browser and navigate to: `http://localhost:3000`

## API Documentation

### Base URL
```
http://localhost:8080/api
```

### Endpoints

| Method | Endpoint        | Description              | Status Code |
|--------|-----------------|--------------------------|-------------|
| GET    | /items          | Get all items            | 200 OK      |
| GET    | /items/{id}     | Get item by ID           | 200 OK      |
| POST   | /items          | Create new item          | 201 Created |
| PUT    | /items/{id}     | Update item              | 200 OK      |
| DELETE | /items?id={id}  | Delete item              | 204 No Content |

### Request/Response Example

**Create Item (POST /api/items)**
```json
Request:
{
  "title": "Sample Item",
  "description": "This is a sample item description"
}

Response (201 Created):
{
  "id": 1,
  "title": "Sample Item",
  "description": "This is a sample item description"
}
```

## Project Structure

```
Project_VueSpringBootItemsCRUD/
├── backend/
│   ├── pom.xml
│   └── src/main/java/com/mycompany/itemservice/
│       ├── ItemServiceApplication.java
│       ├── controller/ItemController.java
│       ├── service/ItemService.java
│       ├── repository/ItemRepository.java
│       ├── entity/ItemEntity.java
│       └── dto/ItemDTO.java
│
├── frontend/
│   ├── package.json
│   ├── vite.config.js
│   └── src/
│       ├── main.js
│       ├── App.vue
│       ├── router/index.js
│       ├── services/ItemService.js
│       ├── components/NavBar.vue
│       └── views/
│           ├── ItemList.vue
│           ├── ItemCreate.vue
│           ├── ItemDetail.vue
│           └── ItemEdit.vue
│
├── CLAUDE.md
├── README.md
├── USAGE.md
└── CHANGELOG.md
```

## Configuration

### Backend (application.properties)

**H2 Database (Development)**
```properties
spring.datasource.url=jdbc:h2:mem:itemdb
spring.h2.console.enabled=true
```

**MySQL (Production)**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/itemdb
spring.datasource.username=root
spring.datasource.password=yourpassword
```

### Frontend (vite.config.js)

The Vite dev server is configured to proxy API requests to the backend:
```javascript
server: {
  port: 3000,
  proxy: {
    '/api': {
      target: 'http://localhost:8080',
      changeOrigin: true
    }
  }
}
```

## Screenshots

### Item List View
Displays all items in a responsive table with action buttons for view, edit, and delete.

### Create/Edit Forms
Clean Bootstrap forms with validation and character counters.

### Delete Confirmation
SweetAlert2 confirmation dialogs prevent accidental deletions.

## Building for Production

### Backend
```bash
cd backend
./mvnw clean package
java -jar target/item-service-0.0.1-SNAPSHOT.jar
```

### Frontend
```bash
cd frontend
npm run build
# Static files generated in dist/ folder
```

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License.

## Acknowledgments

- Course: "Build Fullstack Apps With Vue.js 3 & Spring Boot 3 & Bootstrap 5"
- Instructor: Course Author
- Generated with Claude Code
