package com.example.todo.dto;

import com.example.todo.entity.TodoPriority;
import com.example.todo.entity.TodoStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public class TodoPageQuery {

    private TodoStatus status;
    private TodoPriority priority;

    @Min(1)
    private Long page = 1L;

    @Min(1)
    @Max(10)
    private Long pageSize = 10L;

    public TodoStatus getStatus() {
        return status;
    }

    public void setStatus(TodoStatus status) {
        this.status = status;
    }

    public TodoPriority getPriority() {
        return priority;
    }

    public void setPriority(TodoPriority priority) {
        this.priority = priority;
    }

    public Long getPage() {
        return page;
    }

    public void setPage(Long page) {
        this.page = page;
    }

    public Long getPageSize() {
        return pageSize;
    }

    public void setPageSize(Long pageSize) {
        this.pageSize = pageSize;
    }
}

