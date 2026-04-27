# Tasks: Todo Core

**Input**: Design documents from `/specs/001-todo-core/`
**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Verification**: Every code-changing story includes verification tasks. Backend tests are planned
for service/controller flows, and quickstart.md captures manual end-to-end validation.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- **Backend**: `backend/src/main/java/.../controller`, `service`, `mapper`, `entity`, `dto`, `vo`, `common`
- **Frontend**: `frontend/src/api/todo.ts`, `frontend/src/stores/todo.ts`, `frontend/src/pages`, `frontend/src/components`
- **Database**: `database/migrations`
- **Tests**: `backend/src/test/java/...`, `frontend/tests`

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Initialize the backend, frontend, and database structure needed by all stories.

- [ ] T001 Create backend Spring Boot 3 project structure in backend/
- [ ] T002 Create frontend Vue 3 + Vite + TypeScript project structure in frontend/
- [ ] T003 [P] Configure backend dependencies for Spring Boot 3, MyBatis Plus, MySQL driver, validation, and test support in backend/pom.xml
- [ ] T004 [P] Configure frontend dependencies for Vue 3, Vite, Pinia, Element Plus, HTTP client, and test tooling in frontend/package.json
- [ ] T005 [P] Create database migration directory and baseline migration file in database/migrations/V001__create_sys_todo.sql
- [ ] T006 [P] Configure backend application datasource and MyBatis Plus settings in backend/src/main/resources/application.yml

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Build shared contracts, schema, and infrastructure that all user stories depend on.

**CRITICAL**: No user story work can begin until this phase is complete.

- [ ] T007 Create sys_todo table SQL with explicit columns, constraints, and indexes in database/migrations/V001__create_sys_todo.sql
- [ ] T008 Create Todo entity with fields mapped to sys_todo in backend/src/main/java/.../entity/Todo.java
- [ ] T009 [P] Create priority and status enum definitions in backend/src/main/java/.../entity/TodoPriority.java and backend/src/main/java/.../entity/TodoStatus.java
- [ ] T010 [P] Create unified API response wrapper in backend/src/main/java/.../common/ApiResult.java
- [ ] T011 [P] Create paginated response wrapper in backend/src/main/java/.../vo/PageResult.java
- [ ] T012 [P] Create business exception type in backend/src/main/java/.../common/exception/BusinessException.java
- [ ] T013 Create global exception handler with structured error responses in backend/src/main/java/.../common/exception/GlobalExceptionHandler.java
- [ ] T014 Create TodoMapper interface named TodoMapper in backend/src/main/java/.../mapper/TodoMapper.java
- [ ] T015 Create ITodoService interface in backend/src/main/java/.../service/ITodoService.java
- [ ] T016 Create TodoServiceImpl skeleton with logger and service-level method comments in backend/src/main/java/.../service/impl/TodoServiceImpl.java
- [ ] T017 Create TodoController skeleton with REST route prefix in backend/src/main/java/.../controller/TodoController.java
- [ ] T018 Create frontend Todo API type definitions and request wrapper skeleton in frontend/src/api/todo.ts
- [ ] T019 Create Pinia todo store skeleton for list state, filters, pagination, and loading state in frontend/src/stores/todo.ts

**Checkpoint**: Foundation ready. User story implementation can now begin.

---

## Phase 3: User Story 1 - Create Todo Item (Priority: P1) MVP

**Goal**: Users can create a todo item with title, description, due time, and priority.

**Independent Test**: Create a valid todo from the UI or API and confirm it appears as NOT_COMPLETED with matching fields.

### Verification for User Story 1

- [ ] T020 [P] [US1] Add backend service tests for valid create, missing title, missing priority, and default status in backend/src/test/java/.../service/TodoServiceCreateTest.java
- [ ] T021 [P] [US1] Add backend controller tests for POST /api/todos unified response and validation errors in backend/src/test/java/.../controller/TodoControllerCreateTest.java

### Implementation for User Story 1

- [ ] T022 [P] [US1] Create TodoCreateRequest DTO with validation annotations in backend/src/main/java/.../dto/TodoCreateRequest.java
- [ ] T023 [P] [US1] Create TodoVO response object in backend/src/main/java/.../vo/TodoVO.java
- [ ] T024 [US1] Implement @Transactional createTodo business logic with comments and structured logs in backend/src/main/java/.../service/impl/TodoServiceImpl.java
- [ ] T025 [US1] Implement POST /api/todos endpoint returning ApiResult<TodoVO> in backend/src/main/java/.../controller/TodoController.java
- [ ] T026 [US1] Implement createTodo request method in frontend/src/api/todo.ts
- [ ] T027 [P] [US1] Create Element Plus TodoFormDialog component using <script setup lang="ts"> in frontend/src/components/TodoFormDialog.vue
- [ ] T028 [US1] Wire create action and list refresh in frontend/src/stores/todo.ts
- [ ] T029 [US1] Add create flow to todo page in frontend/src/pages/TodoList.vue
- [ ] T030 [US1] Record create verification result in specs/001-todo-core/quickstart.md

**Checkpoint**: User Story 1 is complete and independently testable.

---

## Phase 4: User Story 2 - Update Todo Item (Priority: P2)

**Goal**: Users can mark a todo as completed and edit todo content.

**Independent Test**: Update an existing todo, mark it completed, and confirm latest content and status are visible.

### Verification for User Story 2

- [ ] T031 [P] [US2] Add backend service tests for update content, complete transition, already-completed idempotency, and missing todo in backend/src/test/java/.../service/TodoServiceUpdateTest.java
- [ ] T032 [P] [US2] Add backend controller tests for PUT /api/todos/{id} and PATCH /api/todos/{id}/complete in backend/src/test/java/.../controller/TodoControllerUpdateTest.java

### Implementation for User Story 2

- [ ] T033 [P] [US2] Create TodoUpdateRequest DTO with validation annotations in backend/src/main/java/.../dto/TodoUpdateRequest.java
- [ ] T034 [US2] Implement @Transactional updateTodo business logic with comments, not-found handling, and structured logs in backend/src/main/java/.../service/impl/TodoServiceImpl.java
- [ ] T035 [US2] Implement @Transactional completeTodo business logic with idempotent completed handling in backend/src/main/java/.../service/impl/TodoServiceImpl.java
- [ ] T036 [US2] Implement PUT /api/todos/{id} and PATCH /api/todos/{id}/complete endpoints in backend/src/main/java/.../controller/TodoController.java
- [ ] T037 [US2] Implement updateTodo and completeTodo request methods in frontend/src/api/todo.ts
- [ ] T038 [US2] Wire edit and complete actions in frontend/src/stores/todo.ts
- [ ] T039 [US2] Add edit and complete UI actions using Element Plus controls in frontend/src/pages/TodoList.vue
- [ ] T040 [US2] Reuse TodoFormDialog for edit mode in frontend/src/components/TodoFormDialog.vue
- [ ] T041 [US2] Record update and complete verification result in specs/001-todo-core/quickstart.md

**Checkpoint**: User Stories 1 and 2 work independently.

---

## Phase 5: User Story 3 - Delete Todo Item (Priority: P3)

**Goal**: Users can delete a todo item after confirmation, and deleted items disappear from all lists.

**Independent Test**: Delete an existing todo, refresh list and filters, and confirm it no longer appears.

### Verification for User Story 3

- [ ] T042 [P] [US3] Add backend service tests for soft delete, missing todo, and excluded deleted rows in backend/src/test/java/.../service/TodoServiceDeleteTest.java
- [ ] T043 [P] [US3] Add backend controller tests for DELETE /api/todos/{id} unified response in backend/src/test/java/.../controller/TodoControllerDeleteTest.java

### Implementation for User Story 3

- [ ] T044 [US3] Implement @Transactional deleteTodo soft-delete business logic with comments and structured logs in backend/src/main/java/.../service/impl/TodoServiceImpl.java
- [ ] T045 [US3] Implement DELETE /api/todos/{id} endpoint returning unified success response in backend/src/main/java/.../controller/TodoController.java
- [ ] T046 [US3] Implement deleteTodo request method in frontend/src/api/todo.ts
- [ ] T047 [US3] Wire delete action and page correction after delete in frontend/src/stores/todo.ts
- [ ] T048 [US3] Add Element Plus delete confirmation flow in frontend/src/pages/TodoList.vue
- [ ] T049 [US3] Record delete verification result in specs/001-todo-core/quickstart.md

**Checkpoint**: User Stories 1 through 3 work independently.

---

## Phase 6: User Story 4 - Filter and Paginate Todo List (Priority: P4)

**Goal**: Users can filter todos by status and priority and browse paginated results with a default page size of 10.

**Independent Test**: Seed mixed todos, apply status and priority filters, move between pages, and confirm at most 10 matching rows per page.

### Verification for User Story 4

- [ ] T050 [P] [US4] Add backend service tests for status filter, priority filter, combined filters, page reset assumptions, and stable ordering in backend/src/test/java/.../service/TodoServiceListTest.java
- [ ] T051 [P] [US4] Add backend controller tests for GET /api/todos query validation and paginated unified response in backend/src/test/java/.../controller/TodoControllerListTest.java
- [ ] T052 [P] [US4] Add frontend store tests for filters, page size 10, and pagination state in frontend/tests/todo-store.spec.ts

### Implementation for User Story 4

- [ ] T053 [P] [US4] Create TodoPageQuery DTO with status, priority, page, and pageSize validation in backend/src/main/java/.../dto/TodoPageQuery.java
- [ ] T054 [US4] Implement listTodos query logic with deleted filter, optional filters, stable ordering, and page size cap in backend/src/main/java/.../service/impl/TodoServiceImpl.java
- [ ] T055 [US4] Implement GET /api/todos endpoint returning ApiResult<PageResult<TodoVO>> in backend/src/main/java/.../controller/TodoController.java
- [ ] T056 [US4] Implement listTodos request method and query types in frontend/src/api/todo.ts
- [ ] T057 [P] [US4] Create Element Plus TodoFilterBar component using <script setup lang="ts"> in frontend/src/components/TodoFilterBar.vue
- [ ] T058 [US4] Implement filter, pagination, page reset, and list loading actions in frontend/src/stores/todo.ts
- [ ] T059 [US4] Render Element Plus table, filters, empty state, and pagination in frontend/src/pages/TodoList.vue
- [ ] T060 [US4] Record filter and pagination verification result in specs/001-todo-core/quickstart.md

**Checkpoint**: All user stories are independently functional.

---

## Phase 7: Polish & Cross-Cutting Concerns

**Purpose**: Validate the whole feature against constitution, contracts, and quickstart.

- [ ] T061 [P] Update OpenAPI contract examples for create, update, complete, delete, and list in specs/001-todo-core/contracts/openapi.yaml
- [ ] T062 [P] Add SQL reconciliation and rollback notes to database/migrations/V001__create_sys_todo.sql
- [ ] T063 Review all service methods for purpose/input/output comments and structured INFO/WARN/ERROR logs in backend/src/main/java/.../service/impl/TodoServiceImpl.java
- [ ] T064 Review all write methods for @Transactional coverage in backend/src/main/java/.../service/impl/TodoServiceImpl.java
- [ ] T065 Run backend tests and record command/result in specs/001-todo-core/quickstart.md
- [ ] T066 Run frontend tests or documented manual frontend validation and record result in specs/001-todo-core/quickstart.md
- [ ] T067 Run full quickstart CRUD validation and record final evidence in specs/001-todo-core/quickstart.md

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies.
- **Foundational (Phase 2)**: Depends on Setup completion and blocks all user stories.
- **User Story 1 (Phase 3)**: Depends on Foundational completion and forms the MVP.
- **User Story 2 (Phase 4)**: Depends on Foundational completion and benefits from US1 form/list components.
- **User Story 3 (Phase 5)**: Depends on Foundational completion and can integrate after list state exists.
- **User Story 4 (Phase 6)**: Depends on Foundational completion and list API/store/page paths.
- **Polish (Phase 7)**: Depends on all selected user stories.

### User Story Dependencies

- **US1 Create Todo**: MVP and first implementation target.
- **US2 Update Todo**: Can be implemented after foundational backend contracts; UI reuse is simpler after US1.
- **US3 Delete Todo**: Can be implemented after foundational backend contracts; UI integration is simpler after US1.
- **US4 Filter and Paginate**: Can be implemented after foundational backend contracts; validates list behavior across created/updated/deleted data.

### Within Each User Story

- Tests first where feasible.
- DTOs and VO updates before service/controller implementation.
- Service logic before controller wiring.
- `@Transactional` before write-operation verification.
- `frontend/src/api/todo.ts` before store/page/component calls.
- Validation, exception handling, comments, and structured logging before story verification.

## Parallel Opportunities

- T003, T004, T005, and T006 can run in parallel after T001/T002 path decisions.
- T009, T010, T011, and T012 can run in parallel during Foundational.
- Story-specific service tests and controller tests can run in parallel.
- Frontend components can be created in parallel with backend DTO/VO work when API contracts are stable.
- US2 and US3 backend service work can proceed in parallel after US1 and Foundational are complete if file ownership is coordinated.

## Parallel Example: User Story 1

```text
Task: "T020 [P] [US1] Add backend service tests for valid create, missing title, missing priority, and default status in backend/src/test/java/.../service/TodoServiceCreateTest.java"
Task: "T021 [P] [US1] Add backend controller tests for POST /api/todos unified response and validation errors in backend/src/test/java/.../controller/TodoControllerCreateTest.java"
Task: "T022 [P] [US1] Create TodoCreateRequest DTO with validation annotations in backend/src/main/java/.../dto/TodoCreateRequest.java"
Task: "T023 [P] [US1] Create TodoVO response object in backend/src/main/java/.../vo/TodoVO.java"
```

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup.
2. Complete Phase 2: Foundational.
3. Complete Phase 3: User Story 1.
4. Stop and validate create flow independently using quickstart.md.

### Incremental Delivery

1. Deliver create flow as MVP.
2. Add update and complete flow.
3. Add delete flow.
4. Add filter and pagination flow.
5. Finish cross-cutting validation, docs, and evidence.

### Team Strategy

1. One developer owns backend foundation and service/controller paths.
2. One developer owns frontend `api/todo.ts`, Pinia store, and Vue components.
3. One developer owns database migration, contracts, and verification evidence.
4. Coordinate edits to `TodoServiceImpl.java`, `TodoController.java`, `frontend/src/stores/todo.ts`, and `frontend/src/pages/TodoList.vue` because multiple stories touch them.

## Notes

- Every task uses exact paths or documented package placeholders from plan.md.
- Code-changing tasks are incomplete without comments, structured logs, exception handling, and verification evidence.
- All successful backend responses must use `{ code: 200, message: "success", data: ... }`.
- All write operations must be implemented at service level with `@Transactional`.
- Todo API calls must remain centralized in `frontend/src/api/todo.ts`.
