# Implementation Plan: Todo Core

**Branch**: `001-todo-core` | **Date**: 2026-04-27 | **Spec**: [spec.md](./spec.md)
**Input**: Feature specification from `/specs/001-todo-core/spec.md`

**Note**: This template is filled in by the `/speckit-plan` command. See `.specify/templates/plan-template.md` for the execution workflow.

## Summary

Build the core todo workflow: create todo items, edit content, mark items completed, delete items,
and browse a paginated list filtered by status and priority. The implementation uses a separated
web application structure: Spring Boot 3 backend with MyBatis Plus and MySQL, plus Vue 3/Vite/Pinia
frontend. Backend CRUD follows Controller -> Service -> Mapper with `Todo` entity in the `entity`
package, `ITodoService` service interface, `TodoMapper` mapper, service-level `@Transactional`
write operations, and unified REST responses.

## Technical Context

**Language/Version**: Java 17+ for Spring Boot 3 backend; TypeScript for Vue 3 frontend  
**Primary Dependencies**: Spring Boot 3, MyBatis Plus, MySQL Connector/J, Bean Validation, Vue 3, Vite, Pinia, Element Plus, Axios or existing HTTP client wrapper  
**Storage**: MySQL table `sys_todo`  
**Testing**: Backend unit/integration tests for service and controller flows; frontend component/store tests where project tooling exists; manual quickstart validation for full CRUD  
**Target Platform**: Web application with RESTful backend and browser frontend  
**Project Type**: Web application with separate backend and frontend directories  
**Performance Goals**: Users can list and filter 50 todo items without visible delay; default page size is 10 items  
**Constraints**: Default page size fixed at 10 for this feature; status update scope is `NOT_COMPLETED -> COMPLETED`; all successful API responses use `{ code: 200, message: "success", data: ... }`  
**Scale/Scope**: Single-user core todo feature; sharing, assignment, authentication, and completed-to-uncompleted reopening are out of scope

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

- **Minimal change**: PASS. Plan adds only todo core CRUD, filtering, pagination, and required supporting structure.
- **Layer boundaries**: PASS. Backend path is Controller -> Service -> Mapper; Mapper owns persistence only.
- **Backend architecture**: PASS. `Todo` lives in `entity`; service interface is `ITodoService`; mapper is `TodoMapper`; create/update/delete/complete operations require service-level `@Transactional`.
- **Naming conventions**: PASS. Java classes use PascalCase; `ITodoService` and `TodoMapper` follow constitution naming.
- **Frontend conventions**: PASS. Vue components use `<script setup lang="ts">`; Element Plus is used for forms, table, filters, pagination, and dialogs; todo API calls are centralized in `frontend/src/api/todo.ts`.
- **REST contract**: PASS. Contracts define RESTful endpoints and unified success response shape.
- **Business comments and logging**: PASS. Service methods will include purpose/input/output/why comments and structured logs for create, update, complete, delete, filter, and pagination outcomes.
- **Validation and exceptions**: PASS. Controller DTO validation covers required fields and enum values; service handles not-found/business exceptions separately from system exceptions.
- **Verification**: PASS. Each user story maps to independent quickstart checks and contract/integration test candidates.
- **Data safety**: PASS. SQL uses explicit columns, enum constraints, indexes for filter/pagination, soft delete for safe deletion, and validation/reconciliation queries.

## Project Structure

### Documentation (this feature)

```text
specs/001-todo-core/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   └── openapi.yaml
└── tasks.md
```

### Source Code (repository root)

```text
backend/
├── src/main/java/.../
│   ├── controller/
│   │   └── TodoController.java
│   ├── service/
│   │   ├── ITodoService.java
│   │   └── impl/TodoServiceImpl.java
│   ├── mapper/
│   │   └── TodoMapper.java
│   ├── entity/
│   │   └── Todo.java
│   ├── dto/
│   │   ├── TodoCreateRequest.java
│   │   ├── TodoUpdateRequest.java
│   │   └── TodoPageQuery.java
│   ├── vo/
│   │   ├── TodoVO.java
│   │   └── PageResult.java
│   └── common/
│       ├── ApiResult.java
│       └── exception/
└── src/test/java/.../

frontend/
├── src/
│   ├── api/
│   │   └── todo.ts
│   ├── stores/
│   │   └── todo.ts
│   ├── pages/
│   │   └── TodoList.vue
│   └── components/
│       ├── TodoFormDialog.vue
│       └── TodoFilterBar.vue
└── tests/

database/
└── migrations/
    └── V001__create_sys_todo.sql
```

**Structure Decision**: Use a web application structure with separated `backend/` and `frontend/`
directories because the feature is front-back separated and communicates through RESTful APIs.

## CRUD Implementation Path

### Create Todo

1. Frontend `TodoFormDialog.vue` validates title and priority before submit.
2. `frontend/src/api/todo.ts` calls `POST /api/todos`.
3. `TodoController#create` validates `TodoCreateRequest`.
4. `ITodoService#createTodo` creates a `Todo` entity with default `NOT_COMPLETED`.
5. `TodoServiceImpl#createTodo` uses `@Transactional`, logs key input/output, calls `TodoMapper.insert`.
6. Response returns `{ code: 200, message: "success", data: TodoVO }`.

### Update Todo Content

1. Frontend opens existing todo in `TodoFormDialog.vue`.
2. `api/todo.ts` calls `PUT /api/todos/{id}`.
3. Controller validates request and id.
4. Service loads existing non-deleted row; if missing, raises business not-found exception.
5. Service updates title, description, due time, priority, and `updated_at` under `@Transactional`.
6. Mapper updates by id with explicit fields.

### Complete Todo

1. Frontend action calls `PATCH /api/todos/{id}/complete`.
2. Service loads existing non-deleted row and checks current status.
3. If already completed, service returns current state idempotently.
4. If not completed, service changes status to `COMPLETED` under `@Transactional`.
5. List refresh preserves active filters and pagination rules.

### Delete Todo

1. Frontend shows Element Plus confirmation dialog.
2. `api/todo.ts` calls `DELETE /api/todos/{id}` after confirmation.
3. Service performs soft delete by setting `deleted = 1` and `updated_at` under `@Transactional`.
4. Deleted item is excluded from all list queries.
5. If current page becomes empty after deletion, frontend requests the nearest valid page.

### List, Filter, and Paginate

1. Frontend `TodoFilterBar.vue` manages status and priority filters.
2. Pinia store preserves filters, page number, page size 10, total, and items.
3. `api/todo.ts` calls `GET /api/todos?status=&priority=&page=&pageSize=10`.
4. Controller validates enum filters and positive pagination values.
5. Service builds a MyBatis Plus query with `deleted = 0`, optional status, optional priority,
   stable ordering by `created_at DESC, id DESC`, and page size capped at 10 for this feature.
6. Response returns page records and total count.

## Complexity Tracking

No constitution violations. No extra complexity exceptions required.
