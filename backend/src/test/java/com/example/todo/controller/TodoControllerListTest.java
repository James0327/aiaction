package com.example.todo.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.todo.common.exception.GlobalExceptionHandler;
import com.example.todo.dto.TodoPageQuery;
import com.example.todo.mapper.TodoMapper;
import com.example.todo.service.ITodoService;
import com.example.todo.vo.PageResult;
import com.example.todo.vo.TodoVO;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TodoController.class)
@Import(GlobalExceptionHandler.class)
class TodoControllerListTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ITodoService todoService;

    @MockBean
    private TodoMapper todoMapper;

    @Test
    void listReturnsPaginatedUnifiedResponse() throws Exception {
        when(todoService.listTodos(any(TodoPageQuery.class))).thenReturn(new PageResult<>(List.of(new TodoVO()), 1L, 1L, 10L));

        mockMvc.perform(get("/api/todos")
                        .param("status", "NOT_COMPLETED")
                        .param("priority", "HIGH")
                        .param("page", "1")
                        .param("pageSize", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.total").value(1))
                .andExpect(jsonPath("$.data.pageSize").value(10));
    }

    @Test
    void listRejectsInvalidPageSize() throws Exception {
        mockMvc.perform(get("/api/todos").param("pageSize", "99"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400));
    }
}
