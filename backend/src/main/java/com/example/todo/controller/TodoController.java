package com.example.todo.controller;

import com.example.todo.common.ApiResult;
import com.example.todo.dto.TodoCreateRequest;
import com.example.todo.dto.TodoPageQuery;
import com.example.todo.dto.TodoUpdateRequest;
import com.example.todo.service.ITodoService;
import com.example.todo.vo.PageResult;
import com.example.todo.vo.TodoVO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final ITodoService todoService;

    public TodoController(ITodoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping
    public ApiResult<TodoVO> create(@Valid @RequestBody TodoCreateRequest request) {
        return ApiResult.success(todoService.createTodo(request));
    }

    @PutMapping("/{id}")
    public ApiResult<TodoVO> update(@PathVariable @Min(1) Long id,
                                    @Valid @RequestBody TodoUpdateRequest request) {
        return ApiResult.success(todoService.updateTodo(id, request));
    }

    @PatchMapping("/{id}/complete")
    public ApiResult<TodoVO> complete(@PathVariable @Min(1) Long id) {
        return ApiResult.success(todoService.completeTodo(id));
    }

    @DeleteMapping("/{id}")
    public ApiResult<Void> delete(@PathVariable @Min(1) Long id) {
        todoService.deleteTodo(id);
        return ApiResult.success(null);
    }

    @GetMapping
    public ApiResult<PageResult<TodoVO>> list(@Valid @ModelAttribute TodoPageQuery query) {
        return ApiResult.success(todoService.listTodos(query));
    }
}

