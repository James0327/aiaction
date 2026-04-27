<template>
  <main class="todo-page">
    <section class="todo-toolbar">
      <TodoFilterBar :status="todoStore.status" :priority="todoStore.priority" @change="todoStore.applyFilters" />
      <el-button type="primary" @click="formDialog?.open()">Create</el-button>
    </section>

    <el-table v-loading="todoStore.loading" :data="todoStore.records" empty-text="No todos found">
      <el-table-column prop="title" label="Title" min-width="180" />
      <el-table-column prop="priority" label="Priority" width="120" />
      <el-table-column prop="status" label="Status" width="150" />
      <el-table-column prop="dueTime" label="Due Time" width="190" />
      <el-table-column label="Actions" width="260">
        <template #default="{ row }">
          <el-button text type="primary" @click="formDialog?.open(row)">Edit</el-button>
          <el-button text type="success" :disabled="row.status === 'COMPLETED'" @click="todoStore.complete(row.id)">
            Complete
          </el-button>
          <el-button text type="danger" @click="confirmDelete(row.id)">Delete</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      background
      layout="prev, pager, next"
      :current-page="todoStore.page"
      :page-size="todoStore.pageSize"
      :total="todoStore.total"
      @current-change="todoStore.changePage"
    />

    <TodoFormDialog ref="formDialog" @submit="saveTodo" />
  </main>
</template>

<script setup lang="ts">
import { ElMessage, ElMessageBox } from 'element-plus'
import { onMounted, ref } from 'vue'
import type { TodoMutationRequest } from '../api/todo'
import TodoFilterBar from '../components/TodoFilterBar.vue'
import TodoFormDialog from '../components/TodoFormDialog.vue'
import { useTodoStore } from '../stores/todo'

const todoStore = useTodoStore()
const formDialog = ref<InstanceType<typeof TodoFormDialog>>()

onMounted(() => {
  todoStore.fetchTodos()
})

async function saveTodo(id: number | undefined, payload: TodoMutationRequest) {
  if (id) {
    await todoStore.update(id, payload)
    ElMessage.success('Todo updated')
  } else {
    await todoStore.create(payload)
    ElMessage.success('Todo created')
  }
}

async function confirmDelete(id: number) {
  await ElMessageBox.confirm('Delete this todo?', 'Confirm', { type: 'warning' })
  await todoStore.remove(id)
  ElMessage.success('Todo deleted')
}
</script>

<style scoped>
.todo-page {
  padding: 24px;
}

.todo-toolbar {
  align-items: center;
  display: flex;
  justify-content: space-between;
  margin-bottom: 16px;
}
</style>

