package com.mycompany.itemservice.service;

import com.mycompany.itemservice.dto.ItemDTO;
import com.mycompany.itemservice.entity.ItemEntity;
import com.mycompany.itemservice.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Item Service Class
 *
 * The service layer contains all business logic and acts as a
 * middle layer in the layered architecture:
 *
 * Controller -> Service -> Repository -> Database
 *
 * The controller talks to the service, and the service talks
 * to the repository. This separation of concerns makes the
 * application easier to maintain and test.
 *
 * This service handles:
 * - Converting between Entity and DTO objects
 * - Business logic validation
 * - Coordinating repository calls
 */
@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    /**
     * Get all items
     *
     * @return List of all items as DTOs
     */
    public List<ItemDTO> getAllItems() {
        List<ItemEntity> entities = itemRepository.findAllByOrderByCreatedAtDesc();
        return entities.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get item by ID
     *
     * @param id The item ID
     * @return Optional containing the item DTO if found
     */
    public Optional<ItemDTO> getItemById(Long id) {
        return itemRepository.findById(id)
                .map(this::convertToDTO);
    }

    /**
     * Create a new item
     *
     * @param itemDTO The item data to create
     * @return The created item as DTO
     */
    public ItemDTO createItem(ItemDTO itemDTO) {
        ItemEntity entity = convertToEntity(itemDTO);
        ItemEntity savedEntity = itemRepository.save(entity);
        return convertToDTO(savedEntity);
    }

    /**
     * Update an existing item
     *
     * @param id The item ID to update
     * @param itemDTO The new item data
     * @return Optional containing the updated item DTO if found
     */
    public Optional<ItemDTO> updateItem(Long id, ItemDTO itemDTO) {
        return itemRepository.findById(id)
                .map(existingEntity -> {
                    existingEntity.setTitle(itemDTO.getTitle());
                    existingEntity.setDescription(itemDTO.getDescription());
                    ItemEntity updatedEntity = itemRepository.save(existingEntity);
                    return convertToDTO(updatedEntity);
                });
    }

    /**
     * Delete an item by ID
     *
     * @param id The item ID to delete
     * @return true if deleted, false if not found
     */
    public boolean deleteItem(Long id) {
        if (itemRepository.existsById(id)) {
            itemRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Search items by title
     *
     * @param title The search term
     * @return List of matching items as DTOs
     */
    public List<ItemDTO> searchByTitle(String title) {
        return itemRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // =====================================================
    // Helper Methods: Entity <-> DTO Conversion
    // =====================================================

    /**
     * Convert Entity to DTO
     *
     * @param entity The entity to convert
     * @return The corresponding DTO
     */
    private ItemDTO convertToDTO(ItemEntity entity) {
        ItemDTO dto = new ItemDTO();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setDescription(entity.getDescription());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }

    /**
     * Convert DTO to Entity
     *
     * @param dto The DTO to convert
     * @return The corresponding entity
     */
    private ItemEntity convertToEntity(ItemDTO dto) {
        ItemEntity entity = new ItemEntity();
        entity.setId(dto.getId());
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        // createdAt and updatedAt are handled by @PrePersist and @PreUpdate
        return entity;
    }
}
