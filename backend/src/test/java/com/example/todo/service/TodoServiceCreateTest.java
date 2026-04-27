package com.example.todo.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.example.todo.common.exception.BusinessException;
import com.example.todo.dto.TodoCreateRequest;
import com.example.todo.entity.Todo;
import com.example.todo.entity.TodoPriority;
import com.example.todo.entity.TodoStatus;
import com.example.todo.mapper.TodoMapper;
import com.example.todo.service.impl.TodoServiceImpl;
import com.example.todo.vo.TodoVO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

@MockitoSettings(strictness = Strictness.LENIENT)
class TodoServiceCreateTest {

    @Mock
    private TodoMapper todoMapper;

    private ITodoService todoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        todoService = new TodoServiceImpl(todoMapper);
        when(todoMapper.insert(any(Todo.class))).thenAnswer(this::assignId);
    }

    @Test
    void createTodoUsesDefaultNotCompletedStatus() {
        TodoCreateRequest request = new TodoCreateRequest();
        request.setTitle("  Write plan  ");
        request.setPriority(TodoPriority.HIGH);

        TodoVO result = todoService.createTodo(request);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getTitle()).isEqualTo("Write plan");
        assertThat(result.getPriority()).isEqualTo(TodoPriority.HIGH);
        assertThat(result.getStatus()).isEqualTo(TodoStatus.NOT_COMPLETED);
    }

    @Test
    void createTodoRejectsMissingTitle() {
        TodoCreateRequest request = new TodoCreateRequest();
        request.setTitle(" ");
        request.setPriority(TodoPriority.MEDIUM);

        assertThatThrownBy(() -> todoService.createTodo(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("title");
    }

    @Test
    void createTodoRejectsMissingPriority() {
        TodoCreateRequest request = new TodoCreateRequest();
        request.setTitle("Task");

        assertThatThrownBy(() -> todoService.createTodo(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("priority");
    }

    private Object assignId(InvocationOnMock invocation) {
        Todo todo = invocation.getArgument(0);
        todo.setId(1L);
        return 1;
    }
}
