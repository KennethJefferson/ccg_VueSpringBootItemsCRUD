import axios from 'axios'

// Base URL for the API - connects to Spring Boot backend
const API_URL = '/api/items'

// Create axios instance with default config
const apiClient = axios.create({
  baseURL: API_URL,
  headers: {
    'Content-Type': 'application/json'
  }
})

/**
 * ItemService - Axios HTTP client service for API calls
 * Provides CRUD operations for Item entities
 */
const ItemService = {
  /**
   * Get all items from the API
   * @returns {Promise} Axios promise with list of items
   */
  getAllItems() {
    return apiClient.get('')
  },

  /**
   * Get a single item by ID
   * @param {number} id - The item ID
   * @returns {Promise} Axios promise with item data
   */
  getItemById(id) {
    return apiClient.get(`/${id}`)
  },

  /**
   * Create a new item
   * @param {Object} item - The item data to create
   * @returns {Promise} Axios promise with created item
   */
  createItem(item) {
    return apiClient.post('', item)
  },

  /**
   * Update an existing item
   * @param {number} id - The item ID to update
   * @param {Object} item - The updated item data
   * @returns {Promise} Axios promise with updated item
   */
  updateItem(id, item) {
    return apiClient.put(`/${id}`, item)
  },

  /**
   * Delete an item by ID
   * Uses request param approach: /api/items?id=1
   * @param {number} id - The item ID to delete
   * @returns {Promise} Axios promise (204 No Content on success)
   */
  deleteItem(id) {
    return apiClient.delete('', { params: { id } })
  }
}

export default ItemService
