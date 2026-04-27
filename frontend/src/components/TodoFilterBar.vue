<template>
  <div class="todo-filter-bar">
    <el-select v-model="localStatus" clearable placeholder="Status" @change="emitChange">
      <el-option label="Not completed" value="NOT_COMPLETED" />
      <el-option label="Completed" value="COMPLETED" />
    </el-select>
    <el-select v-model="localPriority" clearable placeholder="Priority" @change="emitChange">
      <el-option label="High" value="HIGH" />
      <el-option label="Medium" value="MEDIUM" />
      <el-option label="Low" value="LOW" />
    </el-select>
  </div>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import type { TodoPriority, TodoStatus } from '../api/todo'

const props = defineProps<{
  status?: TodoStatus
  priority?: TodoPriority
}>()

const emit = defineEmits<{
  change: [status?: TodoStatus, priority?: TodoPriority]
}>()

const localStatus = ref<TodoStatus | undefined>(props.status)
const localPriority = ref<TodoPriority | undefined>(props.priority)

watch(
  () => [props.status, props.priority],
  () => {
    localStatus.value = props.status
    localPriority.value = props.priority
  }
)

function emitChange() {
  emit('change', localStatus.value, localPriority.value)
}
</script>

<style scoped>
.todo-filter-bar {
  display: flex;
  gap: 12px;
}
</style>

