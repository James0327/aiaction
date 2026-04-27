import { defineStore } from 'pinia'
import {
  completeTodo,
  createTodo,
  deleteTodo,
  listTodos,
  TodoMutationRequest,
  TodoPriority,
  TodoStatus,
  TodoVO,
  updateTodo
} from '../api/todo'

interface TodoState {
  records: TodoVO[]
  total: number
  page: number
  pageSize: number
  status?: TodoStatus
  priority?: TodoPriority
  loading: boolean
}

export const useTodoStore = defineStore('todo', {
  state: (): TodoState => ({
    records: [],
    total: 0,
    page: 1,
    pageSize: 10,
    status: undefined,
    priority: undefined,
    loading: false
  }),
  actions: {
    async fetchTodos() {
      this.loading = true
      try {
        const result = await listTodos({
          status: this.status,
          priority: this.priority,
          page: this.page,
          pageSize: this.pageSize
        })
        this.records = result.records
        this.total = result.total
        this.page = result.page
        this.pageSize = result.pageSize
      } finally {
        this.loading = false
      }
    },
    async create(payload: TodoMutationRequest) {
      await createTodo(payload)
      this.page = 1
      await this.fetchTodos()
    },
    async update(id: number, payload: TodoMutationRequest) {
      await updateTodo(id, payload)
      await this.fetchTodos()
    },
    async complete(id: number) {
      await completeTodo(id)
      await this.fetchTodos()
    },
    async remove(id: number) {
      await deleteTodo(id)
      const maxPage = Math.max(1, Math.ceil((this.total - 1) / this.pageSize))
      this.page = Math.min(this.page, maxPage)
      await this.fetchTodos()
    },
    async applyFilters(status?: TodoStatus, priority?: TodoPriority) {
      this.status = status
      this.priority = priority
      this.page = 1
      await this.fetchTodos()
    },
    async changePage(page: number) {
      this.page = page
      await this.fetchTodos()
    }
  }
})

