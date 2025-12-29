package com.mycompany.itemservice.repository;

import com.mycompany.itemservice.entity.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Item Repository Interface
 *
 * The repository layer acts as a bridge between the service layer
 * and the database. It extends JpaRepository which provides
 * all basic CRUD operations out of the box:
 *
 * - save(entity) - Create or Update
 * - findById(id) - Read by ID
 * - findAll() - Read all
 * - deleteById(id) - Delete by ID
 * - count() - Count all records
 * - existsById(id) - Check if exists
 *
 * Custom query methods can be added using Spring Data JPA
 * naming conventions or @Query annotations.
 *
 * @param ItemEntity - The entity type this repository manages
 * @param Long - The type of the entity's primary key
 */
@Repository
public interface ItemRepository extends JpaRepository<ItemEntity, Long> {

    /**
     * Find items by title (case-insensitive search)
     * Spring Data JPA automatically generates the query
     *
     * @param title The title to search for
     * @return List of items matching the title
     */
    List<ItemEntity> findByTitleContainingIgnoreCase(String title);

    /**
     * Find items by description (case-insensitive search)
     *
     * @param description The description to search for
     * @return List of items matching the description
     */
    List<ItemEntity> findByDescriptionContainingIgnoreCase(String description);

    /**
     * Find items ordered by creation date (newest first)
     *
     * @return List of all items ordered by creation date descending
     */
    List<ItemEntity> findAllByOrderByCreatedAtDesc();
}
