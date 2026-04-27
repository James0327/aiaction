package com.example.todo.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.example.todo.common.exception.BusinessException;
import com.example.todo.dto.TodoUpdateRequest;
import com.example.todo.entity.Todo;
import com.example.todo.entity.TodoPriority;
import com.example.todo.entity.TodoStatus;
import com.example.todo.mapper.TodoMapper;
import com.example.todo.service.impl.TodoServiceImpl;
import com.example.todo.vo.TodoVO;
import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class TodoServiceUpdateTest {

    @Mock
    private TodoMapper todoMapper;

    private ITodoService todoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        todoService = new TodoServiceImpl(todoMapper);
        when(todoMapper.updateById(any(Todo.class))).thenReturn(1);
    }

    @Test
    void updateTodoReplacesEditableContent() {
        when(todoMapper.selectById(1L)).thenReturn(existingTodo(TodoStatus.NOT_COMPLETED));
        TodoUpdateRequest request = new TodoUpdateRequest();
        request.setTitle("Updated");
        request.setPriority(TodoPriority.LOW);

        TodoVO result = todoService.updateTodo(1L, request);

        assertThat(result.getTitle()).isEqualTo("Updated");
        assertThat(result.getPriority()).isEqualTo(TodoPriority.LOW);
    }

    @Test
    void completeTodoTransitionsToCompleted() {
        when(todoMapper.selectById(1L)).thenReturn(existingTodo(TodoStatus.NOT_COMPLETED));

        TodoVO result = todoService.completeTodo(1L);

        assertThat(result.getStatus()).isEqualTo(TodoStatus.COMPLETED);
    }

    @Test
    void completeTodoIsIdempotentWhenAlreadyCompleted() {
        when(todoMapper.selectById(1L)).thenReturn(existingTodo(TodoStatus.COMPLETED));

        TodoVO result = todoService.completeTodo(1L);

        assertThat(result.getStatus()).isEqualTo(TodoStatus.COMPLETED);
    }

    @Test
    void updateTodoRejectsMissingTodo() {
        when(todoMapper.selectById(99L)).thenReturn(null);
        TodoUpdateRequest request = new TodoUpdateRequest();
        request.setTitle("Missing");
        request.setPriority(TodoPriority.MEDIUM);

        assertThatThrownBy(() -> todoService.updateTodo(99L, request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("not found");
    }

    private Todo existingTodo(TodoStatus status) {
        Todo todo = new Todo();
        todo.setId(1L);
        todo.setTitle("Original");
        todo.setPriority(TodoPriority.HIGH);
        todo.setStatus(status);
        todo.setDeleted(0);
        todo.setCreatedAt(LocalDateTime.now());
        todo.setUpdatedAt(LocalDateTime.now());
        return todo;
    }
}

