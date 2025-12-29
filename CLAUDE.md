# CLAUDE.md - Project Documentation

## Project Overview

**Project Name**: Vue.js Spring Boot Items CRUD
**Tech Stack**: Vue.js 3, Spring Boot 3.2, Java 17, Maven, Spring Data JPA, H2/MySQL, Bootstrap 5, Lombok, SweetAlert2
**Architecture**: Layered Architecture (Controller -> Service -> Repository -> Entity)

## Quick Commands

### Backend (Spring Boot)
```bash
cd backend
./mvnw spring-boot:run          # Start backend server (port 8080)
./mvnw clean install            # Build the project
./mvnw test                     # Run tests
```

### Frontend (Vue.js)
```bash
cd frontend
npm install                     # Install dependencies
npm run dev                     # Start dev server (port 3000)
npm run build                   # Build for production
```

## Project Structure

```
Project_VueSpringBootItemsCRUD/
├── backend/
│   ├── pom.xml                                    # Maven dependencies
│   └── src/main/
│       ├── java/com/mycompany/itemservice/
│       │   ├── ItemServiceApplication.java       # Main Spring Boot app
│       │   ├── controller/
│       │   │   └── ItemController.java           # REST endpoints
│       │   ├── service/
│       │   │   └── ItemService.java              # Business logic
│       │   ├── repository/
│       │   │   └── ItemRepository.java           # JPA repository
│       │   ├── entity/
│       │   │   └── ItemEntity.java               # JPA entity
│       │   └── dto/
│       │       └── ItemDTO.java                  # Data transfer object
│       └── resources/
│           └── application.properties            # Config (H2/MySQL)
│
└── frontend/
    ├── package.json                              # NPM dependencies
    ├── vite.config.js                            # Vite configuration
    └── src/
        ├── main.js                               # Vue entry point
        ├── App.vue                               # Root component
        ├── router/
        │   └── index.js                          # Vue Router config
        ├── services/
        │   └── ItemService.js                    # Axios API client
        ├── components/
        │   └── NavBar.vue                        # Navigation bar
        └── views/
            ├── ItemList.vue                      # List all items
            ├── ItemCreate.vue                    # Create new item
            ├── ItemDetail.vue                    # View item details
            └── ItemEdit.vue                      # Edit item form
```

## API Endpoints

| Method | Endpoint        | Description              | Request Body      | Response             |
|--------|-----------------|--------------------------|-------------------|----------------------|
| GET    | /api/items      | Get all items            | -                 | List<ItemDTO>        |
| GET    | /api/items/{id} | Get item by ID           | -                 | ItemDTO              |
| POST   | /api/items      | Create new item          | ItemDTO (JSON)    | ItemDTO (201)        |
| PUT    | /api/items/{id} | Update existing item     | ItemDTO (JSON)    | ItemDTO              |
| DELETE | /api/items?id=  | Delete item by ID        | -                 | 204 No Content       |

## Data Models

### ItemEntity (JPA Entity)
```java
@Entity
@Table(name = "items")
public class ItemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
}
```

### ItemDTO (Data Transfer Object)
```java
public class ItemDTO {
    private Long id;
    private String title;
    private String description;
}
```

## Key Patterns Used

1. **Layered Architecture**: Controller → Service → Repository → Entity
2. **DTO Pattern**: Separate presentation layer from persistence layer
3. **JPA Repository**: `JpaRepository<ItemEntity, Long>` provides CRUD methods
4. **ResponseEntity**: Wrap responses with HTTP status codes
5. **Path Variable vs Request Param**:
   - Path Variable: `/items/{id}` for resource identification
   - Request Param: `/items?id=1` for optional parameters
6. **SweetAlert2**: User-friendly confirmation dialogs and notifications
7. **Vue Router**: SPA navigation with named routes and props

## Configuration Notes

### Database
- **Development**: H2 in-memory database (auto-configured)
- **Production**: MySQL (uncomment properties in application.properties)

### CORS
- Backend configured to accept requests from `http://localhost:3000`
- Vite dev server proxies `/api/*` to `http://localhost:8080`

## Common Issues & Solutions

1. **CORS errors**: Ensure CORS is enabled in ItemController or WebConfig
2. **404 on refresh**: Vue Router uses history mode; configure server for SPA
3. **Port conflicts**: Backend=8080, Frontend=3000 (configurable)

## Development Workflow

1. Start backend: `cd backend && ./mvnw spring-boot:run`
2. Start frontend: `cd frontend && npm run dev`
3. Access app at: `http://localhost:3000`
4. API available at: `http://localhost:8080/api/items`
