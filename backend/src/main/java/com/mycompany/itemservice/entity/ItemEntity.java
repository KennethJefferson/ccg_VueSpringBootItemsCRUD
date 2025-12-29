package com.mycompany.itemservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

/**
 * Item Entity Class
 *
 * This entity class maps to the 'items' table in the database.
 * It represents the ORM (Object Relational Mapping) layer.
 *
 * The entity works closely with the repository layer to perform
 * database operations. JPA annotations define the mapping between
 * this class and the database table.
 *
 * Note: You can change 'item' to any domain object like:
 * - Product, Book, Course, Post, Category, etc.
 * - Just update the field names accordingly
 */
@Entity
@Table(name = "items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemEntity {

    /**
     * Primary Key - Auto-generated ID
     * Uses AUTO strategy for database-specific sequence generation
     */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    /**
     * Item title/name
     * You can add constraints like:
     * @Column(name = "item_title", nullable = false, length = 255)
     */
    private String title;

    /**
     * Item description
     * Can be longer text describing the item
     */
    @Column(length = 1000)
    private String description;

    /**
     * Timestamp when the item was created
     */
    private LocalDateTime createdAt;

    /**
     * Timestamp when the item was last updated
     */
    private LocalDateTime updatedAt;

    /**
     * Called before persisting a new entity
     * Automatically sets creation timestamp
     */
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    /**
     * Called before updating an existing entity
     * Automatically updates the modification timestamp
     */
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
