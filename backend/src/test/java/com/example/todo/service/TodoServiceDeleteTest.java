package com.example.todo.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.todo.common.exception.BusinessException;
import com.example.todo.entity.Todo;
import com.example.todo.entity.TodoPriority;
import com.example.todo.entity.TodoStatus;
import com.example.todo.mapper.TodoMapper;
import com.example.todo.service.impl.TodoServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class TodoServiceDeleteTest {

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
    void deleteTodoSoftDeletesExistingTodo() {
        when(todoMapper.selectById(1L)).thenReturn(existingTodo());

        todoService.deleteTodo(1L);

        ArgumentCaptor<Todo> captor = ArgumentCaptor.forClass(Todo.class);
        verify(todoMapper).updateById(captor.capture());
        org.assertj.core.api.Assertions.assertThat(captor.getValue().getDeleted()).isEqualTo(1);
    }

    @Test
    void deleteTodoRejectsMissingTodo() {
        when(todoMapper.selectById(99L)).thenReturn(null);

        assertThatThrownBy(() -> todoService.deleteTodo(99L))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("not found");
    }

    @Test
    void deleteTodoRejectsAlreadyDeletedTodo() {
        Todo todo = existingTodo();
        todo.setDeleted(1);
        when(todoMapper.selectById(1L)).thenReturn(todo);

        assertThatThrownBy(() -> todoService.deleteTodo(1L))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("not found");
    }

    private Todo existingTodo() {
        Todo todo = new Todo();
        todo.setId(1L);
        todo.setTitle("Task");
        todo.setPriority(TodoPriority.HIGH);
        todo.setStatus(TodoStatus.NOT_COMPLETED);
        todo.setDeleted(0);
        return todo;
    }
}

