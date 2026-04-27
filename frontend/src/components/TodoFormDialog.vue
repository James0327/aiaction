<template>
  <el-dialog v-model="visible" :title="form.id ? 'Edit Todo' : 'Create Todo'" width="520px">
    <el-form ref="formRef" :model="form" :rules="rules" label-width="96px">
      <el-form-item label="Title" prop="title">
        <el-input v-model="form.title" maxlength="100" show-word-limit />
      </el-form-item>
      <el-form-item label="Description" prop="description">
        <el-input v-model="form.description" maxlength="1000" show-word-limit type="textarea" />
      </el-form-item>
      <el-form-item label="Due Time" prop="dueTime">
        <el-date-picker v-model="form.dueTime" type="datetime" value-format="YYYY-MM-DDTHH:mm:ss" />
      </el-form-item>
      <el-form-item label="Priority" prop="priority">
        <el-select v-model="form.priority" placeholder="Select priority">
          <el-option label="High" value="HIGH" />
          <el-option label="Medium" value="MEDIUM" />
          <el-option label="Low" value="LOW" />
        </el-select>
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="visible = false">Cancel</el-button>
      <el-button type="primary" @click="submit">Save</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import type { FormInstance, FormRules } from 'element-plus'
import { reactive, ref } from 'vue'
import type { TodoMutationRequest, TodoPriority, TodoVO } from '../api/todo'

interface TodoFormState extends TodoMutationRequest {
  id?: number
}

const emit = defineEmits<{
  submit: [id: number | undefined, payload: TodoMutationRequest]
}>()

const visible = ref(false)
const formRef = ref<FormInstance>()
const form = reactive<TodoFormState>({
  title: '',
  description: '',
  dueTime: '',
  priority: 'MEDIUM'
})

const rules: FormRules<TodoFormState> = {
  title: [{ required: true, message: 'Title is required', trigger: 'blur' }],
  priority: [{ required: true, message: 'Priority is required', trigger: 'change' }]
}

function open(todo?: TodoVO) {
  form.id = todo?.id
  form.title = todo?.title ?? ''
  form.description = todo?.description ?? ''
  form.dueTime = todo?.dueTime ?? ''
  form.priority = (todo?.priority ?? 'MEDIUM') as TodoPriority
  visible.value = true
}

async function submit() {
  const valid = await formRef.value?.validate()
  if (!valid) {
    return
  }
  emit('submit', form.id, {
    title: form.title.trim(),
    description: form.description || null,
    dueTime: form.dueTime || null,
    priority: form.priority
  })
  visible.value = false
}

defineExpose({ open })
</script>

