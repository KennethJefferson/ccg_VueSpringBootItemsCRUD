package com.mycompany.itemservice.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

/**
 * Item Data Transfer Object (DTO)
 *
 * DTO classes work closely on the presentation layer, more closely
 * with the controller. They act as a wrapper to transfer data
 * between the service layer and the frontend.
 *
 * In larger projects, DTOs may:
 * - Contain different fields than the entity
 * - Aggregate data from multiple entities
 * - Exclude sensitive fields (like passwords)
 * - Include computed/derived fields
 *
 * For this project, DTO mirrors the Entity fields,
 * but the separation allows for future flexibility.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemDTO {

    /**
     * Item ID - matches entity ID
     */
    private Long id;

    /**
     * Item title
     */
    private String title;

    /**
     * Item description
     */
    private String description;

    /**
     * Creation timestamp
     */
    private LocalDateTime createdAt;

    /**
     * Last update timestamp
     */
    private LocalDateTime updatedAt;

    /**
     * Constructor for creating new items (without ID)
     * Used when creating items from frontend forms
     */
    public ItemDTO(String title, String description) {
        this.title = title;
        this.description = description;
    }
}
