# Research: Todo Core

## Decision: Spring Boot 3 + MyBatis Plus backend

**Rationale**: Matches requested stack and constitution requirements for clear Controller -> Service
-> Mapper layering. MyBatis Plus provides standard CRUD helpers while allowing explicit service
business logic, validation, logging, and transactional boundaries.

**Alternatives considered**: Spring Data JPA was not selected because the user requested MyBatis
Plus. Plain MyBatis was not selected because MyBatis Plus reduces repetitive mapper code for simple
CRUD while still supporting explicit SQL when needed.

## Decision: MySQL `sys_todo` table with soft delete

**Rationale**: Soft delete keeps delete operations recoverable and avoids sudden data loss during
early feature development. All list and detail queries must include `deleted = 0`.

**Alternatives considered**: Hard delete is simpler but less safe for auditing and mistaken deletes.
Separate history table is unnecessary for the current core scope.

## Decision: Enum-like string values for priority and status

**Rationale**: String values such as `HIGH`, `MEDIUM`, `LOW`, `NOT_COMPLETED`, and `COMPLETED` keep
records readable and align directly with API and UI concepts. MySQL `CHECK` constraints document
allowed values where supported.

**Alternatives considered**: Numeric codes are compact but require lookup documentation and can make
debugging less direct. Native MySQL `ENUM` was not selected to keep future migration changes simpler.

## Decision: Stable pagination by `created_at DESC, id DESC`

**Rationale**: A deterministic order avoids duplicate or missing rows between pages for a stable
filtered result set. The `id` tie-breaker handles rows created at the same timestamp.

**Alternatives considered**: Sorting only by due time may be useful later, but the spec does not
request user-controlled sorting. Sorting only by creation time can be unstable when timestamps tie.

## Decision: Centralized frontend todo API wrapper and Pinia store

**Rationale**: Constitution requires todo API calls in `api/todo.ts`. A Pinia store keeps filters,
pagination, list data, and loading/error state consistent across page and dialog components.

**Alternatives considered**: Calling endpoints directly from components would duplicate request
logic and violate the constitution. A storeless page implementation is possible but becomes harder
to maintain once filtering, pagination, and mutations interact.
