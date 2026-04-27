package com.example.todo.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.todo.dto.TodoPageQuery;
import com.example.todo.entity.Todo;
import com.example.todo.entity.TodoPriority;
import com.example.todo.entity.TodoStatus;
import com.example.todo.mapper.TodoMapper;
import com.example.todo.service.impl.TodoServiceImpl;
import com.example.todo.vo.PageResult;
import com.example.todo.vo.TodoVO;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class TodoServiceListTest {

    @Mock
    private TodoMapper todoMapper;

    private ITodoService todoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        todoService = new TodoServiceImpl(todoMapper);
    }

    @Test
    void listTodosReturnsPagedRecordsWithPageSizeCap() {
        when(todoMapper.selectPage(any(Page.class), any(Wrapper.class))).thenAnswer(invocation -> {
            Page<Todo> page = invocation.getArgument(0);
            page.setTotal(1);
            page.setRecords(List.of(todo()));
            return page;
        });
        TodoPageQuery query = new TodoPageQuery();
        query.setStatus(TodoStatus.NOT_COMPLETED);
        query.setPriority(TodoPriority.HIGH);
        query.setPage(1L);
        query.setPageSize(99L);

        PageResult<TodoVO> result = todoService.listTodos(query);

        assertThat(result.getPageSize()).isEqualTo(10L);
        assertThat(result.getTotal()).isEqualTo(1L);
        assertThat(result.getRecords()).hasSize(1);
        assertThat(result.getRecords().get(0).getStatus()).isEqualTo(TodoStatus.NOT_COMPLETED);
    }

    private Todo todo() {
        Todo todo = new Todo();
        todo.setId(1L);
        todo.setTitle("Task");
        todo.setPriority(TodoPriority.HIGH);
        todo.setStatus(TodoStatus.NOT_COMPLETED);
        todo.setDeleted(0);
        todo.setCreatedAt(LocalDateTime.now());
        todo.setUpdatedAt(LocalDateTime.now());
        return todo;
    }
}

