<template>
  <div class="item-create">
    <div class="row justify-content-center">
      <div class="col-lg-8 col-md-10">
        <div class="card shadow-sm">
          <div class="card-header bg-primary text-white">
            <h4 class="mb-0">
              <i class="bi bi-plus-circle me-2"></i>
              Create New Item
            </h4>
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
                <router-link to="/items" class="btn btn-outline-secondary">
                  <i class="bi bi-arrow-left me-1"></i>
                  Cancel
                </router-link>
                <button
                  type="submit"
                  class="btn btn-primary"
                  :disabled="submitting"
                >
                  <span v-if="submitting">
                    <span class="spinner-border spinner-border-sm me-1"></span>
                    Creating...
                  </span>
                  <span v-else>
                    <i class="bi bi-check-lg me-1"></i>
                    Create Item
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
  name: 'ItemCreate',
  data() {
    return {
      item: {
        title: '',
        description: ''
      },
      errors: {},
      submitting: false
    }
  },
  methods: {
    validateForm() {
      this.errors = {}

      if (!this.item.title || this.item.title.trim() === '') {
        this.errors.title = 'Title is required'
      } else if (this.item.title.length < 2) {
        this.errors.title = 'Title must be at least 2 characters'
      }

      return Object.keys(this.errors).length === 0
    },

    async submitForm() {
      if (!this.validateForm()) {
        return
      }

      this.submitting = true

      try {
        const response = await ItemService.createItem({
          title: this.item.title.trim(),
          description: this.item.description ? this.item.description.trim() : ''
        })

        await Swal.fire({
          title: 'Success!',
          text: 'Item has been created successfully.',
          icon: 'success',
          timer: 2000,
          showConfirmButton: false
        })

        // Navigate to the created item's detail page
        this.$router.push(`/items/${response.data.id}`)
      } catch (err) {
        console.error('Error creating item:', err)

        let errorMessage = 'Failed to create item. Please try again.'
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
.item-create {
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
  border-color: #0d6efd;
  box-shadow: 0 0 0 0.2rem rgba(13, 110, 253, 0.15);
}

.form-label {
  font-weight: 500;
}
</style>
