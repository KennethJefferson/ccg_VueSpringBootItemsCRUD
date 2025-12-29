# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - 2024-12-29

### Added

#### Backend (Spring Boot 3.2)
- **ItemEntity**: JPA entity with `id`, `title`, and `description` fields
- **ItemDTO**: Data Transfer Object for presentation layer separation
- **ItemRepository**: Spring Data JPA repository extending `JpaRepository`
- **ItemService**: Business logic layer with CRUD operations
- **ItemController**: REST controller with 5 endpoints
  - `GET /api/items` - Retrieve all items
  - `GET /api/items/{id}` - Retrieve single item by ID
  - `POST /api/items` - Create new item (returns 201)
  - `PUT /api/items/{id}` - Update existing item
  - `DELETE /api/items?id=` - Delete item (returns 204)
- **H2 Database**: In-memory database for development
- **MySQL Support**: Configuration ready for production
- **Lombok Integration**: Reduced boilerplate code with `@Getter` and `@Setter`
- **CORS Configuration**: Cross-origin support for frontend

#### Frontend (Vue.js 3)
- **Vue Router 4**: SPA routing with history mode
- **ItemService.js**: Axios HTTP client for API communication
- **NavBar.vue**: Bootstrap 5 navigation with active state styling
- **ItemList.vue**:
  - Responsive table with all items
  - Loading and error states
  - Empty state with call-to-action
  - Truncated descriptions
  - Action buttons (view, edit, delete)
- **ItemCreate.vue**:
  - Form with validation
  - Character counter for description
  - Loading state during submission
  - Error handling with SweetAlert2
- **ItemDetail.vue**:
  - Full item display
  - Quick actions (edit, delete)
  - Back to list navigation
- **ItemEdit.vue**:
  - Pre-populated form
  - Change detection (no submit if unchanged)
  - Validation and error handling
- **SweetAlert2**: Beautiful confirmation dialogs and notifications
- **Bootstrap 5**: Responsive design with cards, tables, and forms
- **Vite**: Fast development server with API proxying

### Technical Decisions

1. **Layered Architecture**: Controller → Service → Repository → Entity
   - Separation of concerns
   - Testability
   - Maintainability

2. **DTO Pattern**: Separate ItemDTO from ItemEntity
   - Decouples presentation from persistence
   - Enables different field sets per layer
   - Facilitates API versioning

3. **ResponseEntity Wrapper**: All API responses wrapped
   - Consistent response format
   - Proper HTTP status codes
   - Flexibility for future enhancements

4. **Path Variable vs Request Param**:
   - Path Variable for resource identification (`/items/{id}`)
   - Request Param for optional parameters (`/items?id=1`)
   - Demonstrated both approaches in DELETE endpoint

5. **204 No Content for DELETE**:
   - Changed from 404 to 204 after deletion
   - Ensures success callback in frontend
   - Follows REST best practices

### File Structure

```
18 files created:
├── Backend (8 files)
│   ├── pom.xml
│   ├── application.properties
│   ├── ItemServiceApplication.java
│   ├── entity/ItemEntity.java
│   ├── dto/ItemDTO.java
│   ├── repository/ItemRepository.java
│   ├── service/ItemService.java
│   └── controller/ItemController.java
│
├── Frontend (10 files)
│   ├── package.json
│   ├── vite.config.js
│   ├── index.html
│   ├── src/main.js
│   ├── src/App.vue
│   ├── src/router/index.js
│   ├── src/services/ItemService.js
│   ├── src/components/NavBar.vue
│   └── src/views/
│       ├── ItemList.vue
│       ├── ItemCreate.vue
│       ├── ItemDetail.vue
│       └── ItemEdit.vue
│
└── Documentation (4 files)
    ├── CLAUDE.md
    ├── README.md
    ├── USAGE.md
    └── CHANGELOG.md
```

### Dependencies

#### Backend
- Spring Boot 3.2.x
- Spring Data JPA
- H2 Database
- MySQL Connector
- Lombok

#### Frontend
- Vue.js 3.3.x
- Vue Router 4.2.x
- Axios 1.6.x
- Bootstrap 5.3.x
- SweetAlert2 11.10.x
- Vite 5.0.x

---

## [Unreleased]

### Planned Features
- [ ] Search/filter functionality
- [ ] Pagination for large datasets
- [ ] Form validation on backend (Bean Validation)
- [ ] Unit tests (JUnit, Vitest)
- [ ] Integration tests
- [ ] Docker containerization
- [ ] CI/CD pipeline
- [ ] Authentication & Authorization
- [ ] Audit logging (created_at, updated_at)
