# Usage Guide

This guide provides detailed instructions for using the Vue.js Spring Boot Items CRUD application.

## Table of Contents
1. [Setup Instructions](#setup-instructions)
2. [Running the Application](#running-the-application)
3. [Using the Application](#using-the-application)
4. [Testing the API](#testing-the-api)
5. [Database Management](#database-management)
6. [Troubleshooting](#troubleshooting)

---

## Setup Instructions

### Prerequisites Check

**Java 17+**
```bash
java -version
# Expected: java version "17.x.x" or higher
```

**Node.js 18+**
```bash
node -v
# Expected: v18.x.x or higher

npm -v
# Expected: 9.x.x or higher
```

### Installing Dependencies

**Backend (Maven)**
```bash
cd backend
./mvnw clean install
# Downloads all Java dependencies and compiles the project
```

**Frontend (npm)**
```bash
cd frontend
npm install
# Installs Vue.js, Bootstrap, Axios, SweetAlert2, and other dependencies
```

---

## Running the Application

### Development Mode

**Step 1: Start the Backend**
```bash
cd backend
./mvnw spring-boot:run
```
Wait for: `Started ItemServiceApplication in X.XXX seconds`

**Step 2: Start the Frontend**
```bash
cd frontend
npm run dev
```
Access the app at: `http://localhost:3000`

### Production Mode

**Backend**
```bash
cd backend
./mvnw clean package
java -jar target/item-service-0.0.1-SNAPSHOT.jar
```

**Frontend**
```bash
cd frontend
npm run build
# Deploy the dist/ folder to your web server
```

---

## Using the Application

### Navigation

The application has a navigation bar with two main links:
- **All Items** - View the complete list of items
- **Add Item** - Create a new item

### Viewing Items

1. Navigate to the home page or click "All Items"
2. Items are displayed in a table with ID, Title, and Description
3. Each row has action buttons:
   - 👁️ **View** - See full item details
   - ✏️ **Edit** - Modify the item
   - 🗑️ **Delete** - Remove the item

### Creating Items

1. Click "Add Item" or "Add New Item" button
2. Fill in the form:
   - **Title** (required): 2-255 characters
   - **Description** (optional): Up to 1000 characters
3. Click "Create Item"
4. Success message appears; redirects to item details

### Viewing Item Details

1. Click the 👁️ (eye) icon on any item
2. See full title and description
3. Options to edit or delete from this view

### Editing Items

1. Click the ✏️ (pencil) icon on any item
2. Modify the title and/or description
3. Click "Update Item"
4. Success message appears; redirects to item details

### Deleting Items

1. Click the 🗑️ (trash) icon on any item
2. Confirm the deletion in the popup dialog
3. Item is removed; success message appears

---

## Testing the API

### Using cURL

**Get All Items**
```bash
curl http://localhost:8080/api/items
```

**Get Single Item**
```bash
curl http://localhost:8080/api/items/1
```

**Create Item**
```bash
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -d '{"title":"Test Item","description":"Test description"}'
```

**Update Item**
```bash
curl -X PUT http://localhost:8080/api/items/1 \
  -H "Content-Type: application/json" \
  -d '{"id":1,"title":"Updated Title","description":"Updated description"}'
```

**Delete Item**
```bash
curl -X DELETE "http://localhost:8080/api/items?id=1"
```

### Using Postman

Import these settings:
- **Base URL**: `http://localhost:8080/api`
- **Headers**: `Content-Type: application/json`

Create a collection with the five CRUD operations listed above.

---

## Database Management

### H2 Console (Development)

Access the H2 console at: `http://localhost:8080/h2-console`

**Connection Settings:**
- JDBC URL: `jdbc:h2:mem:itemdb`
- Username: `sa`
- Password: (leave empty)

**Sample Queries:**
```sql
-- View all items
SELECT * FROM ITEMS;

-- Insert test data
INSERT INTO ITEMS (TITLE, DESCRIPTION) VALUES ('Test', 'Test description');

-- Delete all items
DELETE FROM ITEMS;
```

### Switching to MySQL

1. Create a MySQL database:
```sql
CREATE DATABASE itemdb;
```

2. Update `backend/src/main/resources/application.properties`:
```properties
# Comment out H2 settings
# spring.datasource.url=jdbc:h2:mem:itemdb

# Uncomment MySQL settings
spring.datasource.url=jdbc:mysql://localhost:3306/itemdb
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

3. Restart the backend application

---

## Troubleshooting

### Common Issues

**Issue: CORS Error**
```
Access to XMLHttpRequest blocked by CORS policy
```
**Solution**: Ensure the backend has CORS configured for `http://localhost:3000`

---

**Issue: Backend Not Starting**
```
Port 8080 already in use
```
**Solution**: Kill the process using port 8080 or change the port in `application.properties`:
```properties
server.port=8081
```

---

**Issue: Frontend Not Connecting to Backend**
```
Network Error or 404
```
**Solution**:
1. Ensure backend is running on port 8080
2. Check Vite proxy configuration in `vite.config.js`
3. Verify the API URL in `ItemService.js`

---

**Issue: Page Refresh Returns 404**
```
Cannot GET /items/1
```
**Solution**: Vue Router uses history mode. Configure your production server for SPA:

**Nginx:**
```nginx
location / {
  try_files $uri $uri/ /index.html;
}
```

---

**Issue: SweetAlert Not Showing**
```
Swal is not defined
```
**Solution**: Ensure SweetAlert2 is imported in the component:
```javascript
import Swal from 'sweetalert2'
```

---

### Getting Help

1. Check the browser console for JavaScript errors
2. Check the backend console for Java exceptions
3. Use the H2 console to verify database state
4. Test API endpoints directly with cURL or Postman

---

## Additional Resources

- [Vue.js 3 Documentation](https://vuejs.org/guide/introduction.html)
- [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Bootstrap 5 Documentation](https://getbootstrap.com/docs/5.3/)
- [SweetAlert2 Documentation](https://sweetalert2.github.io/)
- [Axios Documentation](https://axios-http.com/docs/intro)
