package com.example.todo.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.todo.common.exception.GlobalExceptionHandler;
import com.example.todo.dto.TodoUpdateRequest;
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
class TodoControllerUpdateTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ITodoService todoService;

    @MockBean
    private TodoMapper todoMapper;

    @Test
    void updateReturnsUnifiedSuccessResponse() throws Exception {
        when(todoService.updateTodo(eq(1L), any(TodoUpdateRequest.class))).thenReturn(todoVO(TodoStatus.NOT_COMPLETED));

        mockMvc.perform(put("/api/todos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Updated\",\"priority\":\"LOW\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.title").value("Updated"));
    }

    @Test
    void completeReturnsCompletedTodo() throws Exception {
        when(todoService.completeTodo(1L)).thenReturn(todoVO(TodoStatus.COMPLETED));

        mockMvc.perform(patch("/api/todos/1/complete"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.status").value("COMPLETED"));
    }

    private TodoVO todoVO(TodoStatus status) {
        TodoVO vo = new TodoVO();
        vo.setId(1L);
        vo.setTitle(status == TodoStatus.COMPLETED ? "Task" : "Updated");
        vo.setPriority(TodoPriority.LOW);
        vo.setStatus(status);
        return vo;
    }
}
