---

description: "Task list template for feature implementation"
---

# Tasks: [FEATURE NAME]

**Input**: Design documents from `/specs/[###-feature-name]/`
**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Verification**: Every code-changing story MUST include verification tasks. Prefer automated tests;
when automation is not feasible, include documented manual validation with exact steps and expected
results.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- **Single project**: `src/`, `tests/` at repository root
- **Web app**: backend follows Controller -> Service -> Mapper with entities under an `entity`
  package; frontend uses Vue `<script setup lang="ts">`, Element Plus, and `api/todo.ts`
- **Mobile**: `api/src/`, `ios/src/` or `android/src/`
- Paths shown below assume single project - adjust based on plan.md structure

<!-- 
  ============================================================================
  IMPORTANT: The tasks below are SAMPLE TASKS for illustration purposes only.
  
  The /speckit-tasks command MUST replace these with actual tasks based on:
  - User stories from spec.md (with their priorities P1, P2, P3...)
  - Feature requirements from plan.md
  - Entities from data-model.md
  - Endpoints from contracts/
  
  Tasks MUST be organized by user story so each story can be:
  - Implemented independently
  - Tested independently
  - Delivered as an MVP increment
  
  DO NOT keep these sample tasks in the generated tasks.md file.
  ============================================================================
-->

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization and basic structure

- [ ] T001 Create project structure per implementation plan
- [ ] T002 Initialize [language] project with [framework] dependencies
- [ ] T003 [P] Configure linting and formatting tools

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure that MUST be complete before ANY user story can be implemented

**⚠️ CRITICAL**: No user story work can begin until this phase is complete

Examples of foundational tasks (adjust based on your project):

- [ ] T004 Setup database schema and migrations framework
- [ ] T005 [P] Implement authentication/authorization framework
- [ ] T006 [P] Setup API routing and middleware structure
- [ ] T007 Create base entities that all stories depend on
- [ ] T008 Configure error handling and logging infrastructure
- [ ] T009 Setup environment configuration management
- [ ] T010 Define validation, exception, and structured logging conventions for this feature
- [ ] T011 Define RESTful response wrapper and frontend API conventions in `api/todo.ts`
- [ ] T012 Confirm backend package layout for controller, service, mapper, and entity layers

**Checkpoint**: Foundation ready - user story implementation can now begin in parallel

---

## Phase 3: User Story 1 - [Title] (Priority: P1) 🎯 MVP

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own]

### Verification for User Story 1

> **NOTE: Prefer tests written before implementation. If tests are not feasible, document manual
> validation steps and expected results before marking the story complete.**

- [ ] T013 [P] [US1] Contract test for [endpoint] in tests/contract/test_[name].py
- [ ] T014 [P] [US1] Integration test for [user journey] in tests/integration/test_[name].py

### Implementation for User Story 1

- [ ] T015 [P] [US1] Create [Entity1] entity in backend entity package
- [ ] T016 [P] [US1] Create Mapper interface named `[Entity]Mapper`
- [ ] T017 [US1] Implement Service interface named `I[Entity]Service`
- [ ] T018 [US1] Implement Controller REST endpoint returning unified response shape
- [ ] T019 [US1] Add `@Transactional` to create/update/delete service operations
- [ ] T020 [US1] Add boundary validation and business-safe error handling
- [ ] T021 [US1] Add purpose/input/output comments for core business logic
- [ ] T022 [US1] Add structured INFO/WARN/ERROR logging for user story 1 operations
- [ ] T023 [US1] Implement Vue component with `<script setup lang="ts">` and Element Plus
- [ ] T024 [US1] Route Todo API calls through `api/todo.ts`
- [ ] T025 [US1] Verify user story 1 independently and record evidence in quickstart.md

**Checkpoint**: At this point, User Story 1 should be fully functional and testable independently

---

## Phase 4: User Story 2 - [Title] (Priority: P2)

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own]

### Verification for User Story 2

- [ ] T026 [P] [US2] Contract test for [endpoint] in tests/contract/test_[name].py
- [ ] T027 [P] [US2] Integration test for [user journey] in tests/integration/test_[name].py

### Implementation for User Story 2

- [ ] T028 [P] [US2] Create [Entity] entity in backend entity package
- [ ] T029 [US2] Implement Mapper, `I[Entity]Service`, and Controller REST flow
- [ ] T030 [US2] Add `@Transactional` to create/update/delete service operations
- [ ] T031 [US2] Add validation, exception handling, comments, and structured logs
- [ ] T032 [US2] Implement Vue/Element Plus UI and centralize calls in `api/todo.ts`
- [ ] T033 [US2] Integrate with User Story 1 components (if needed)
- [ ] T034 [US2] Verify user story 2 independently and record evidence in quickstart.md

**Checkpoint**: At this point, User Stories 1 AND 2 should both work independently

---

## Phase 5: User Story 3 - [Title] (Priority: P3)

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own]

### Verification for User Story 3

- [ ] T035 [P] [US3] Contract test for [endpoint] in tests/contract/test_[name].py
- [ ] T036 [P] [US3] Integration test for [user journey] in tests/integration/test_[name].py

### Implementation for User Story 3

- [ ] T037 [P] [US3] Create [Entity] entity in backend entity package
- [ ] T038 [US3] Implement Mapper, `I[Entity]Service`, and Controller REST flow
- [ ] T039 [US3] Add `@Transactional` to create/update/delete service operations
- [ ] T040 [US3] Add validation, exception handling, comments, and structured logs
- [ ] T041 [US3] Implement Vue/Element Plus UI and centralize calls in `api/todo.ts`
- [ ] T042 [US3] Verify user story 3 independently and record evidence in quickstart.md

**Checkpoint**: All user stories should now be independently functional

---

[Add more user story phases as needed, following the same pattern]

---

## Phase N: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories

- [ ] TXXX [P] Documentation updates in docs/
- [ ] TXXX Code cleanup and refactoring
- [ ] TXXX Performance optimization across all stories
- [ ] TXXX [P] Additional unit tests (if requested) in tests/unit/
- [ ] TXXX Security hardening
- [ ] TXXX Run quickstart.md validation

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS all user stories
- **User Stories (Phase 3+)**: All depend on Foundational phase completion
  - User stories can then proceed in parallel (if staffed)
  - Or sequentially in priority order (P1 → P2 → P3)
- **Polish (Final Phase)**: Depends on all desired user stories being complete

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational (Phase 2) - No dependencies on other stories
- **User Story 2 (P2)**: Can start after Foundational (Phase 2) - May integrate with US1 but should be independently testable
- **User Story 3 (P3)**: Can start after Foundational (Phase 2) - May integrate with US1/US2 but should be independently testable

### Within Each User Story

- Tests, when feasible, MUST be written and FAIL before implementation
- Entity package and Mapper before services
- Services before controllers/endpoints
- `@Transactional` before write-operation verification
- `api/todo.ts` before Vue components call backend APIs
- Validation, exception handling, comments, and structured logging before story verification
- Core implementation before integration
- Story complete before moving to next priority

### Parallel Opportunities

- All Setup tasks marked [P] can run in parallel
- All Foundational tasks marked [P] can run in parallel (within Phase 2)
- Once Foundational phase completes, all user stories can start in parallel (if team capacity allows)
- All tests for a user story marked [P] can run in parallel
- Models within a story marked [P] can run in parallel
- Different user stories can be worked on in parallel by different team members

---

## Parallel Example: User Story 1

```bash
# Launch all tests for User Story 1 together (when tests are feasible):
Task: "Contract test for [endpoint] in tests/contract/test_[name].py"
Task: "Integration test for [user journey] in tests/integration/test_[name].py"

# Launch independent backend layer files for User Story 1 together:
Task: "Create [Entity1] entity in backend entity package"
Task: "Create [Entity1]Mapper interface"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational (CRITICAL - blocks all stories)
3. Complete Phase 3: User Story 1
4. **STOP and VALIDATE**: Test User Story 1 independently
5. Deploy/demo if ready

### Incremental Delivery

1. Complete Setup + Foundational → Foundation ready
2. Add User Story 1 → Test independently → Deploy/Demo (MVP!)
3. Add User Story 2 → Test independently → Deploy/Demo
4. Add User Story 3 → Test independently → Deploy/Demo
5. Each story adds value without breaking previous stories

### Parallel Team Strategy

With multiple developers:

1. Team completes Setup + Foundational together
2. Once Foundational is done:
   - Developer A: User Story 1
   - Developer B: User Story 2
   - Developer C: User Story 3
3. Stories complete and integrate independently

---

## Notes

- [P] tasks = different files, no dependencies
- [Story] label maps task to specific user story for traceability
- Each user story should be independently completable and testable
- Code-changing tasks are incomplete without comments, logging, exception handling, and verification evidence
- Verify tests fail before implementing when tests are feasible
- Commit after each task or logical group
- Stop at any checkpoint to validate story independently
- Avoid: vague tasks, same file conflicts, cross-story dependencies that break independence
