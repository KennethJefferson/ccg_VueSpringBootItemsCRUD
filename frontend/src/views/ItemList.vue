<template>
  <div class="item-list">
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>
        <i class="bi bi-collection me-2"></i>
        All Items
      </h2>
      <router-link to="/items/create" class="btn btn-primary">
        <i class="bi bi-plus-lg me-1"></i>
        Add New Item
      </router-link>
    </div>

    <!-- Loading State -->
    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border text-primary" role="status">
        <span class="visually-hidden">Loading...</span>
      </div>
      <p class="mt-2 text-muted">Loading items...</p>
    </div>

    <!-- Error State -->
    <div v-else-if="error" class="alert alert-danger" role="alert">
      <i class="bi bi-exclamation-triangle me-2"></i>
      {{ error }}
      <button @click="fetchItems" class="btn btn-sm btn-outline-danger ms-3">
        Retry
      </button>
    </div>

    <!-- Empty State -->
    <div v-else-if="items.length === 0" class="text-center py-5">
      <i class="bi bi-inbox display-1 text-muted"></i>
      <h4 class="mt-3 text-muted">No Items Found</h4>
      <p class="text-muted">Start by adding your first item.</p>
      <router-link to="/items/create" class="btn btn-primary">
        <i class="bi bi-plus-lg me-1"></i>
        Add First Item
      </router-link>
    </div>

    <!-- Items Table -->
    <div v-else class="table-responsive">
      <table class="table table-hover table-striped align-middle">
        <thead class="table-dark">
          <tr>
            <th scope="col" style="width: 80px">#ID</th>
            <th scope="col">Title</th>
            <th scope="col">Description</th>
            <th scope="col" style="width: 200px" class="text-center">Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in items" :key="item.id">
            <td>
              <span class="badge bg-secondary">{{ item.id }}</span>
            </td>
            <td>
              <strong>{{ item.title }}</strong>
            </td>
            <td>
              <span class="text-muted">
                {{ truncateDescription(item.description) }}
              </span>
            </td>
            <td class="text-center">
              <div class="btn-group" role="group">
                <router-link
                  :to="`/items/${item.id}`"
                  class="btn btn-sm btn-outline-info"
                  title="View Details"
                >
                  <i class="bi bi-eye"></i>
                </router-link>
                <router-link
                  :to="`/items/${item.id}/edit`"
                  class="btn btn-sm btn-outline-warning"
                  title="Edit Item"
                >
                  <i class="bi bi-pencil"></i>
                </router-link>
                <button
                  @click="confirmDelete(item)"
                  class="btn btn-sm btn-outline-danger"
                  title="Delete Item"
                >
                  <i class="bi bi-trash"></i>
                </button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Items Count -->
    <div v-if="items.length > 0" class="mt-3 text-muted">
      <small>
        <i class="bi bi-info-circle me-1"></i>
        Showing {{ items.length }} item(s)
      </small>
    </div>
  </div>
</template>

<script>
import ItemService from '../services/ItemService'
import Swal from 'sweetalert2'

export default {
  name: 'ItemList',
  data() {
    return {
      items: [],
      loading: true,
      error: null
    }
  },
  mounted() {
    this.fetchItems()
  },
  methods: {
    async fetchItems() {
      this.loading = true
      this.error = null
      try {
        const response = await ItemService.getAllItems()
        this.items = response.data
      } catch (err) {
        console.error('Error fetching items:', err)
        this.error = 'Failed to load items. Please try again.'
      } finally {
        this.loading = false
      }
    },

    truncateDescription(description) {
      if (!description) return 'No description'
      return description.length > 80
        ? description.substring(0, 80) + '...'
        : description
    },

    async confirmDelete(item) {
      const result = await Swal.fire({
        title: 'Delete Item?',
        html: `Are you sure you want to delete <strong>"${item.title}"</strong>?<br>This action cannot be undone.`,
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#dc3545',
        cancelButtonColor: '#6c757d',
        confirmButtonText: 'Yes, delete it!',
        cancelButtonText: 'Cancel'
      })

      if (result.isConfirmed) {
        await this.deleteItem(item.id)
      }
    },

    async deleteItem(id) {
      try {
        await ItemService.deleteItem(id)

        // Remove item from local array
        this.items = this.items.filter(item => item.id !== id)

        await Swal.fire({
          title: 'Deleted!',
          text: 'The item has been deleted successfully.',
          icon: 'success',
          timer: 2000,
          showConfirmButton: false
        })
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
.item-list {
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

.table th {
  font-weight: 600;
  text-transform: uppercase;
  font-size: 0.85rem;
  letter-spacing: 0.5px;
}

.btn-group .btn {
  padding: 0.375rem 0.625rem;
}

.table tbody tr {
  transition: background-color 0.2s ease;
}

.table tbody tr:hover {
  background-color: rgba(13, 110, 253, 0.05) !important;
}
</style>
