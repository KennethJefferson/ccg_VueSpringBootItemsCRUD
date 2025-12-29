package com.mycompany.itemservice.controller;

import com.mycompany.itemservice.dto.ItemDTO;
import com.mycompany.itemservice.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Item Controller - REST API Endpoints
 *
 * The controller layer connects REST API URL endpoints to our Java application.
 * It handles HTTP requests and returns appropriate responses.
 *
 * Layered Architecture:
 * Client Request -> Controller -> Service -> Repository -> Database
 *
 * REST API Endpoints:
 * - GET    /api/items       - Get all items
 * - GET    /api/items/{id}  - Get item by ID
 * - POST   /api/items       - Create new item
 * - PUT    /api/items/{id}  - Update item
 * - DELETE /api/items/{id}  - Delete item
 *
 * @CrossOrigin enables CORS for Vue.js frontend on port 8081
 */
@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = {"http://localhost:8081", "http://localhost:5173"})
public class ItemController {

    @Autowired
    private ItemService itemService;

    /**
     * GET /api/items
     * Retrieve all items
     *
     * @return List of all items
     */
    @GetMapping
    public ResponseEntity<List<ItemDTO>> getAllItems() {
        List<ItemDTO> items = itemService.getAllItems();
        return ResponseEntity.ok(items);
    }

    /**
     * GET /api/items/{id}
     * Retrieve a single item by ID
     *
     * @param id The item ID
     * @return The item if found, 404 if not
     */
    @GetMapping("/{id}")
    public ResponseEntity<ItemDTO> getItemById(@PathVariable Long id) {
        return itemService.getItemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * POST /api/items
     * Create a new item
     *
     * Request Body:
     * {
     *   "title": "Item Title",
     *   "description": "Item Description"
     * }
     *
     * @param itemDTO The item data to create
     * @return The created item with 201 status
     */
    @PostMapping
    public ResponseEntity<ItemDTO> createItem(@RequestBody ItemDTO itemDTO) {
        ItemDTO createdItem = itemService.createItem(itemDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdItem);
    }

    /**
     * PUT /api/items/{id}
     * Update an existing item
     *
     * Request Body:
     * {
     *   "title": "Updated Title",
     *   "description": "Updated Description"
     * }
     *
     * @param id The item ID to update
     * @param itemDTO The new item data
     * @return The updated item if found, 404 if not
     */
    @PutMapping("/{id}")
    public ResponseEntity<ItemDTO> updateItem(@PathVariable Long id, @RequestBody ItemDTO itemDTO) {
        return itemService.updateItem(id, itemDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * DELETE /api/items/{id}
     * Delete an item by ID
     *
     * @param id The item ID to delete
     * @return 204 No Content if deleted, 404 if not found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        if (itemService.deleteItem(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * GET /api/items/search?title=searchTerm
     * Search items by title
     *
     * @param title The search term
     * @return List of matching items
     */
    @GetMapping("/search")
    public ResponseEntity<List<ItemDTO>> searchItems(@RequestParam String title) {
        List<ItemDTO> items = itemService.searchByTitle(title);
        return ResponseEntity.ok(items);
    }
}
