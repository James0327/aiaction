package com.example.todo.service;

import com.example.todo.dto.TodoCreateRequest;
import com.example.todo.dto.TodoPageQuery;
import com.example.todo.dto.TodoUpdateRequest;
import com.example.todo.vo.PageResult;
import com.example.todo.vo.TodoVO;

public interface ITodoService {

    TodoVO createTodo(TodoCreateRequest request);

    TodoVO updateTodo(Long id, TodoUpdateRequest request);

    TodoVO completeTodo(Long id);

    void deleteTodo(Long id);

    PageResult<TodoVO> listTodos(TodoPageQuery query);
}

