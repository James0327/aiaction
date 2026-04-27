package com.example.todo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.todo.common.exception.BusinessException;
import com.example.todo.dto.TodoCreateRequest;
import com.example.todo.dto.TodoPageQuery;
import com.example.todo.dto.TodoUpdateRequest;
import com.example.todo.entity.Todo;
import com.example.todo.entity.TodoPriority;
import com.example.todo.entity.TodoStatus;
import com.example.todo.mapper.TodoMapper;
import com.example.todo.service.ITodoService;
import com.example.todo.vo.PageResult;
import com.example.todo.vo.TodoVO;
import java.time.LocalDateTime;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TodoServiceImpl implements ITodoService {

    private static final Logger log = LoggerFactory.getLogger(TodoServiceImpl.class);
    private static final int ACTIVE = 0;
    private static final int DELETED = 1;
    private static final long MAX_PAGE_SIZE = 10L;

    private final TodoMapper todoMapper;

    public TodoServiceImpl(TodoMapper todoMapper) {
        this.todoMapper = todoMapper;
    }

    /**
     * Purpose: create a new todo from user input.
     * Input: title, optional description, optional due time, and required priority.
     * Output: the created todo view object with default NOT_COMPLETED status.
     * Key logic: normalize the title, set safe defaults, persist once, then return the saved state.
     */
    @Override
    @Transactional
    public TodoVO createTodo(TodoCreateRequest request) {
        String title = normalizeTitle(request.getTitle());
        Todo todo = new Todo();
        todo.setTitle(title);
        todo.setDescription(request.getDescription());
        todo.setDueTime(request.getDueTime());
        todo.setPriority(requirePriority(request.getPriority()));
        todo.setStatus(TodoStatus.NOT_COMPLETED);
        todo.setDeleted(ACTIVE);
        LocalDateTime now = LocalDateTime.now();
        todo.setCreatedAt(now);
        todo.setUpdatedAt(now);

        int inserted = todoMapper.insert(todo);
        log.info("todo.create title={} priority={} inserted={} id={}",
                title, request.getPriority(), inserted, todo.getId());
        return toVO(todo);
    }

    /**
     * Purpose: replace editable todo content while preserving identity and lifecycle fields.
     * Input: todo id and the latest title, description, due time, and priority.
     * Output: updated todo view object.
     * Key logic: load active row first so missing/deleted data becomes a business exception.
     */
    @Override
    @Transactional
    public TodoVO updateTodo(Long id, TodoUpdateRequest request) {
        Todo existing = requireActiveTodo(id);
        existing.setTitle(normalizeTitle(request.getTitle()));
        existing.setDescription(request.getDescription());
        existing.setDueTime(request.getDueTime());
        existing.setPriority(requirePriority(request.getPriority()));
        existing.setUpdatedAt(LocalDateTime.now());

        int updated = todoMapper.updateById(existing);
        log.info("todo.update id={} priority={} updated={}", id, request.getPriority(), updated);
        return toVO(existing);
    }

    /**
     * Purpose: complete a todo item according to the supported NOT_COMPLETED -> COMPLETED flow.
     * Input: todo id.
     * Output: completed todo view object, or the current completed object when already completed.
     * Key logic: make completion idempotent so repeated user clicks do not create errors.
     */
    @Override
    @Transactional
    public TodoVO completeTodo(Long id) {
        Todo existing = requireActiveTodo(id);
        if (TodoStatus.COMPLETED == existing.getStatus()) {
            log.info("todo.complete id={} alreadyCompleted=true", id);
            return toVO(existing);
        }
        existing.setStatus(TodoStatus.COMPLETED);
        existing.setUpdatedAt(LocalDateTime.now());

        int updated = todoMapper.updateById(existing);
        log.info("todo.complete id={} updated={}", id, updated);
        return toVO(existing);
    }

    /**
     * Purpose: remove a todo from all user-facing lists using soft delete.
     * Input: todo id.
     * Output: no response body; callers receive the unified success wrapper.
     * Key logic: preserve data for safety by marking deleted instead of physically deleting.
     */
    @Override
    @Transactional
    public void deleteTodo(Long id) {
        Todo existing = requireActiveTodo(id);
        existing.setDeleted(DELETED);
        existing.setUpdatedAt(LocalDateTime.now());

        int updated = todoMapper.updateById(existing);
        log.info("todo.delete id={} updated={}", id, updated);
    }

    /**
     * Purpose: return an active todo page matching optional status and priority filters.
     * Input: status, priority, page number, and page size.
     * Output: records, total count, current page, and effective page size.
     * Key logic: filter deleted rows, cap page size to 10, and use a stable order.
     */
    @Override
    public PageResult<TodoVO> listTodos(TodoPageQuery query) {
        long page = query.getPage() == null || query.getPage() < 1 ? 1L : query.getPage();
        long pageSize = query.getPageSize() == null ? MAX_PAGE_SIZE : Math.min(query.getPageSize(), MAX_PAGE_SIZE);

        LambdaQueryWrapper<Todo> wrapper = new LambdaQueryWrapper<Todo>()
                .eq(Todo::getDeleted, ACTIVE)
                .eq(query.getStatus() != null, Todo::getStatus, query.getStatus())
                .eq(query.getPriority() != null, Todo::getPriority, query.getPriority())
                .orderByDesc(Todo::getCreatedAt)
                .orderByDesc(Todo::getId);

        IPage<Todo> result = todoMapper.selectPage(new Page<>(page, pageSize), wrapper);
        List<TodoVO> records = result.getRecords().stream().map(this::toVO).toList();
        log.info("todo.list status={} priority={} page={} pageSize={} total={} records={}",
                query.getStatus(), query.getPriority(), page, pageSize, result.getTotal(), records.size());
        return new PageResult<>(records, result.getTotal(), page, pageSize);
    }

    private Todo requireActiveTodo(Long id) {
        if (id == null || id < 1) {
            log.warn("todo.invalid_id id={}", id);
            throw new BusinessException(400, "todo id must be positive");
        }
        Todo todo = todoMapper.selectById(id);
        if (todo == null || DELETED == nullSafeDeleted(todo)) {
            log.warn("todo.not_found id={}", id);
            throw new BusinessException(404, "todo not found or deleted");
        }
        return todo;
    }

    private int nullSafeDeleted(Todo todo) {
        return todo.getDeleted() == null ? ACTIVE : todo.getDeleted();
    }

    private String normalizeTitle(String title) {
        String normalized = title == null ? "" : title.trim();
        if (normalized.isEmpty()) {
            throw new BusinessException(400, "todo title is required");
        }
        return normalized;
    }

    private TodoPriority requirePriority(TodoPriority priority) {
        if (priority == null) {
            throw new BusinessException(400, "todo priority is required");
        }
        return priority;
    }

    private TodoVO toVO(Todo todo) {
        TodoVO vo = new TodoVO();
        vo.setId(todo.getId());
        vo.setTitle(todo.getTitle());
        vo.setDescription(todo.getDescription());
        vo.setDueTime(todo.getDueTime());
        vo.setPriority(todo.getPriority());
        vo.setStatus(todo.getStatus());
        vo.setCreatedAt(todo.getCreatedAt());
        vo.setUpdatedAt(todo.getUpdatedAt());
        return vo;
    }
}
