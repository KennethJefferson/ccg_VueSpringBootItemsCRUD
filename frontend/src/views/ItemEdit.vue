<template>
  <div class="item-edit">
    <!-- Loading State -->
    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border text-primary" role="status">
        <span class="visually-hidden">Loading...</span>
      </div>
      <p class="mt-2 text-muted">Loading item...</p>
    </div>

    <!-- Error State -->
    <div v-else-if="error" class="alert alert-danger" role="alert">
      <i class="bi bi-exclamation-triangle me-2"></i>
      {{ error }}
      <router-link to="/items" class="btn btn-sm btn-outline-danger ms-3">
        Back to List
      </router-link>
    </div>

    <!-- Edit Form -->
    <div v-else class="row justify-content-center">
      <div class="col-lg-8 col-md-10">
        <div class="card shadow-sm">
          <div class="card-header bg-warning d-flex justify-content-between align-items-center">
            <h4 class="mb-0">
              <i class="bi bi-pencil-square me-2"></i>
              Edit Item
            </h4>
            <span class="badge bg-dark">ID: {{ item.id }}</span>
          </div>
          <div class="card-body">
            <form @submit.prevent="submitForm">
              <!-- Title Field -->
              <div class="mb-3">
                <label for="title" class="form-label">
                  <i class="bi bi-type me-1"></i>
                  Title <span class="text-danger">*</span>
                </label>
                <input
                  type="text"
                  class="form-control"
                  :class="{ 'is-invalid': errors.title }"
                  id="title"
                  v-model="item.title"
                  placeholder="Enter item title"
                  required
                  maxlength="255"
                />
                <div v-if="errors.title" class="invalid-feedback">
                  {{ errors.title }}
                </div>
              </div>

              <!-- Description Field -->
              <div class="mb-4">
                <label for="description" class="form-label">
                  <i class="bi bi-text-paragraph me-1"></i>
                  Description
                </label>
                <textarea
                  class="form-control"
                  :class="{ 'is-invalid': errors.description }"
                  id="description"
                  v-model="item.description"
                  rows="5"
                  placeholder="Enter item description (optional)"
                  maxlength="1000"
                ></textarea>
                <div v-if="errors.description" class="invalid-feedback">
                  {{ errors.description }}
                </div>
                <small class="text-muted">
                  {{ item.description ? item.description.length : 0 }}/1000 characters
                </small>
              </div>

              <!-- Form Actions -->
              <div class="d-flex justify-content-between align-items-center">
                <div>
                  <router-link to="/items" class="btn btn-outline-secondary me-2">
                    <i class="bi bi-x-lg me-1"></i>
                    Cancel
                  </router-link>
                  <router-link :to="`/items/${item.id}`" class="btn btn-outline-info">
                    <i class="bi bi-eye me-1"></i>
                    View Details
                  </router-link>
                </div>
                <button
                  type="submit"
                  class="btn btn-warning"
                  :disabled="submitting"
                >
                  <span v-if="submitting">
                    <span class="spinner-border spinner-border-sm me-1"></span>
                    Updating...
                  </span>
                  <span v-else>
                    <i class="bi bi-check-lg me-1"></i>
                    Update Item
                  </span>
                </button>
              </div>
            </form>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import ItemService from '../services/ItemService'
import Swal from 'sweetalert2'

export default {
  name: 'ItemEdit',
  props: {
    id: {
      type: [String, Number],
      required: true
    }
  },
  data() {
    return {
      item: {
        id: null,
        title: '',
        description: ''
      },
      originalItem: null,
      errors: {},
      loading: true,
      error: null,
      submitting: false
    }
  },
  mounted() {
    this.fetchItem()
  },
  watch: {
    id() {
      this.fetchItem()
    }
  },
  methods: {
    async fetchItem() {
      this.loading = true
      this.error = null

      try {
        const response = await ItemService.getItemById(this.id)
        this.item = { ...response.data }
        this.originalItem = { ...response.data }
      } catch (err) {
        console.error('Error fetching item:', err)
        if (err.response && err.response.status === 404) {
          this.error = 'Item not found.'
        } else {
          this.error = 'Failed to load item. Please try again.'
        }
      } finally {
        this.loading = false
      }
    },

    validateForm() {
      this.errors = {}

      if (!this.item.title || this.item.title.trim() === '') {
        this.errors.title = 'Title is required'
      } else if (this.item.title.length < 2) {
        this.errors.title = 'Title must be at least 2 characters'
      }

      return Object.keys(this.errors).length === 0
    },

    hasChanges() {
      return (
        this.item.title !== this.originalItem.title ||
        this.item.description !== this.originalItem.description
      )
    },

    async submitForm() {
      if (!this.validateForm()) {
        return
      }

      // Check if there are actual changes
      if (!this.hasChanges()) {
        await Swal.fire({
          title: 'No Changes',
          text: 'No changes were made to the item.',
          icon: 'info',
          timer: 2000,
          showConfirmButton: false
        })
        return
      }

      this.submitting = true

      try {
        await ItemService.updateItem(this.item.id, {
          id: this.item.id,
          title: this.item.title.trim(),
          description: this.item.description ? this.item.description.trim() : ''
        })

        await Swal.fire({
          title: 'Success!',
          text: 'Item has been updated successfully.',
          icon: 'success',
          timer: 2000,
          showConfirmButton: false
        })

        // Navigate to detail page
        this.$router.push(`/items/${this.item.id}`)
      } catch (err) {
        console.error('Error updating item:', err)

        let errorMessage = 'Failed to update item. Please try again.'
        if (err.response && err.response.data && err.response.data.message) {
          errorMessage = err.response.data.message
        }

        await Swal.fire({
          title: 'Error!',
          text: errorMessage,
          icon: 'error'
        })
      } finally {
        this.submitting = false
      }
    }
  }
}
</script>

<style scoped>
.item-edit {
  animation: slideIn 0.3s ease-out;
}

@keyframes slideIn {
  from {
    opacity: 0;
    transform: translateY(-20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.card {
  border: none;
  border-radius: 10px;
}

.card-header {
  border-radius: 10px 10px 0 0 !important;
}

.form-control:focus {
  border-color: #ffc107;
  box-shadow: 0 0 0 0.2rem rgba(255, 193, 7, 0.25);
}

.form-label {
  font-weight: 500;
}

.btn-warning {
  color: #212529;
}
</style>
