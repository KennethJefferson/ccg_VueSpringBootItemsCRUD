<template>
  <div class="item-detail">
    <!-- Loading State -->
    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border text-primary" role="status">
        <span class="visually-hidden">Loading...</span>
      </div>
      <p class="mt-2 text-muted">Loading item details...</p>
    </div>

    <!-- Error State -->
    <div v-else-if="error" class="alert alert-danger" role="alert">
      <i class="bi bi-exclamation-triangle me-2"></i>
      {{ error }}
      <router-link to="/items" class="btn btn-sm btn-outline-danger ms-3">
        Back to List
      </router-link>
    </div>

    <!-- Item Details -->
    <div v-else-if="item" class="row justify-content-center">
      <div class="col-lg-8 col-md-10">
        <div class="card shadow-sm">
          <div class="card-header bg-info text-white d-flex justify-content-between align-items-center">
            <h4 class="mb-0">
              <i class="bi bi-info-circle me-2"></i>
              Item Details
            </h4>
            <span class="badge bg-light text-info">ID: {{ item.id }}</span>
          </div>
          <div class="card-body">
            <!-- Title -->
            <div class="mb-4">
              <label class="form-label text-muted small text-uppercase">
                <i class="bi bi-type me-1"></i>
                Title
              </label>
              <h3 class="mb-0">{{ item.title }}</h3>
            </div>

            <hr />

            <!-- Description -->
            <div class="mb-4">
              <label class="form-label text-muted small text-uppercase">
                <i class="bi bi-text-paragraph me-1"></i>
                Description
              </label>
              <p class="mb-0" :class="{ 'text-muted fst-italic': !item.description }">
                {{ item.description || 'No description provided' }}
              </p>
            </div>

            <hr />

            <!-- Actions -->
            <div class="d-flex justify-content-between align-items-center mt-4">
              <router-link to="/items" class="btn btn-outline-secondary">
                <i class="bi bi-arrow-left me-1"></i>
                Back to List
              </router-link>
              <div>
                <router-link
                  :to="`/items/${item.id}/edit`"
                  class="btn btn-warning me-2"
                >
                  <i class="bi bi-pencil me-1"></i>
                  Edit
                </router-link>
                <button
                  @click="confirmDelete"
                  class="btn btn-danger"
                >
                  <i class="bi bi-trash me-1"></i>
                  Delete
                </button>
              </div>
            </div>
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
  name: 'ItemDetail',
  props: {
    id: {
      type: [String, Number],
      required: true
    }
  },
  data() {
    return {
      item: null,
      loading: true,
      error: null
    }
  },
  mounted() {
    this.fetchItem()
  },
  watch: {
    // Re-fetch if ID changes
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
        this.item = response.data
      } catch (err) {
        console.error('Error fetching item:', err)
        if (err.response && err.response.status === 404) {
          this.error = 'Item not found.'
        } else {
          this.error = 'Failed to load item details. Please try again.'
        }
      } finally {
        this.loading = false
      }
    },

    async confirmDelete() {
      const result = await Swal.fire({
        title: 'Delete Item?',
        html: `Are you sure you want to delete <strong>"${this.item.title}"</strong>?<br>This action cannot be undone.`,
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#dc3545',
        cancelButtonColor: '#6c757d',
        confirmButtonText: 'Yes, delete it!',
        cancelButtonText: 'Cancel'
      })

      if (result.isConfirmed) {
        await this.deleteItem()
      }
    },

    async deleteItem() {
      try {
        await ItemService.deleteItem(this.item.id)

        await Swal.fire({
          title: 'Deleted!',
          text: 'The item has been deleted successfully.',
          icon: 'success',
          timer: 2000,
          showConfirmButton: false
        })

        // Navigate back to list
        this.$router.push('/items')
      } catch (err) {
        console.error('Error deleting item:', err)
        await Swal.fire({
          title: 'Error!',
          text: 'Failed to delete the item. Please try again.',
          icon: 'error'
        })
      }
    }
  }
}
</script>

<style scoped>
.item-detail {
  animation: fadeIn 0.3s ease-in-out;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(10px);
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

.form-label {
  font-weight: 600;
  letter-spacing: 0.5px;
}

h3 {
  font-weight: 600;
  color: #333;
}

hr {
  opacity: 0.1;
}
</style>
