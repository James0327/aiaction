import { createPinia, setActivePinia } from 'pinia'
import { beforeEach, describe, expect, it, vi } from 'vitest'
import { useTodoStore } from '../src/stores/todo'

vi.mock('../src/api/todo', () => ({
  listTodos: vi.fn().mockResolvedValue({ records: [], total: 0, page: 1, pageSize: 10 }),
  createTodo: vi.fn().mockResolvedValue({}),
  updateTodo: vi.fn().mockResolvedValue({}),
  completeTodo: vi.fn().mockResolvedValue({}),
  deleteTodo: vi.fn().mockResolvedValue(undefined)
}))

describe('todo store', () => {
  beforeEach(() => {
    setActivePinia(createPinia())
  })

  it('resets to page one when filters change', async () => {
    const store = useTodoStore()
    store.page = 3

    await store.applyFilters('NOT_COMPLETED', 'HIGH')

    expect(store.page).toBe(1)
    expect(store.pageSize).toBe(10)
    expect(store.status).toBe('NOT_COMPLETED')
    expect(store.priority).toBe('HIGH')
  })
})

