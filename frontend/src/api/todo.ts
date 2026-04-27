import axios from 'axios'

export type TodoPriority = 'HIGH' | 'MEDIUM' | 'LOW'
export type TodoStatus = 'NOT_COMPLETED' | 'COMPLETED'

export interface ApiResult<T> {
  code: number
  message: string
  data: T
}

export interface TodoVO {
  id: number
  title: string
  description?: string | null
  dueTime?: string | null
  priority: TodoPriority
  status: TodoStatus
  createdAt: string
  updatedAt: string
}

export interface TodoMutationRequest {
  title: string
  description?: string | null
  dueTime?: string | null
  priority: TodoPriority
}

export interface TodoPageQuery {
  status?: TodoStatus
  priority?: TodoPriority
  page: number
  pageSize: number
}

export interface PageResult<T> {
  records: T[]
  total: number
  page: number
  pageSize: number
}

const http = axios.create({
  baseURL: '/api',
  timeout: 10000
})

async function unwrap<T>(request: Promise<{ data: ApiResult<T> }>): Promise<T> {
  const response = await request
  if (response.data.code !== 200) {
    throw new Error(response.data.message)
  }
  return response.data.data
}

export function createTodo(payload: TodoMutationRequest): Promise<TodoVO> {
  return unwrap(http.post<ApiResult<TodoVO>>('/todos', payload))
}

export function updateTodo(id: number, payload: TodoMutationRequest): Promise<TodoVO> {
  return unwrap(http.put<ApiResult<TodoVO>>(`/todos/${id}`, payload))
}

export function completeTodo(id: number): Promise<TodoVO> {
  return unwrap(http.patch<ApiResult<TodoVO>>(`/todos/${id}/complete`))
}

export function deleteTodo(id: number): Promise<void> {
  return unwrap(http.delete<ApiResult<void>>(`/todos/${id}`))
}

export function listTodos(query: TodoPageQuery): Promise<PageResult<TodoVO>> {
  return unwrap(http.get<ApiResult<PageResult<TodoVO>>>('/todos', { params: query }))
}

