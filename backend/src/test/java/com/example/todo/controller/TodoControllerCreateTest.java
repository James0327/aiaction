package com.example.todo.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.todo.common.exception.GlobalExceptionHandler;
import com.example.todo.dto.TodoCreateRequest;
import com.example.todo.entity.TodoPriority;
import com.example.todo.entity.TodoStatus;
import com.example.todo.mapper.TodoMapper;
import com.example.todo.service.ITodoService;
import com.example.todo.vo.TodoVO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TodoController.class)
@Import(GlobalExceptionHandler.class)
class TodoControllerCreateTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ITodoService todoService;

    @MockBean
    private TodoMapper todoMapper;

    @Test
    void createReturnsUnifiedSuccessResponse() throws Exception {
        when(todoService.createTodo(any(TodoCreateRequest.class))).thenReturn(todoVO());

        mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Task\",\"priority\":\"HIGH\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("success"))
                .andExpect(jsonPath("$.data.status").value("NOT_COMPLETED"));
    }

    @Test
    void createReturnsValidationErrorForMissingTitle() throws Exception {
        mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"priority\":\"HIGH\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400));
    }

    private TodoVO todoVO() {
        TodoVO vo = new TodoVO();
        vo.setId(1L);
        vo.setTitle("Task");
        vo.setPriority(TodoPriority.HIGH);
        vo.setStatus(TodoStatus.NOT_COMPLETED);
        return vo;
    }
}
