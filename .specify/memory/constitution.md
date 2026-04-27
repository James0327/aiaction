<!--
Sync Impact Report
Version change: 1.0.0 -> 1.1.0
Modified principles:
- II. Explicit Layer Boundaries -> II. Explicit Layer Boundaries
- Technical and Data Standards -> Technical, Frontend, and Data Standards
Added sections:
- Backend architecture, naming, frontend, and REST response constraints
Removed sections:
- None
Templates requiring updates:
- UPDATED .specify/templates/plan-template.md
- UPDATED .specify/templates/spec-template.md
- UPDATED .specify/templates/tasks-template.md
- N/A .specify/templates/commands/*.md (directory is not present)
Follow-up TODOs:
- None
-->
# Enterprise Todo App Constitution

## Core Principles

### I. Minimal, Reviewable Change
Every change MUST be the smallest coherent change that solves the stated problem. Work MUST
follow existing project conventions before introducing new patterns, abstractions, dependencies,
or configuration. Unrelated refactors are prohibited unless they are required to restore
correctness. When a trade-off exists, the plan MUST separate the minimal fix, the best-practice
option, and the recommended path with reasoning.

Rationale: This project values predictable maintenance and reviewability over clever or broad
rewrites.

### II. Explicit Layer Boundaries
Backend code MUST strictly follow the Controller -> Service -> Mapper layered architecture.
Controllers handle REST I/O and boundary validation, services own business rules and transaction
boundaries, and Mapper interfaces own persistence access only. Entity classes MUST live under an
`entity` package. All write operations, including create, update, and delete flows, MUST be guarded
with `@Transactional` at the service operation boundary. Business logic MUST NOT be placed in Mapper
code, and persistence details MUST NOT leak into user-facing behavior unless explicitly part of the
feature contract.

Rationale: Clear layer ownership keeps enterprise workflows testable, auditable, and easier to
change safely.

### III. Commented, Logged Business Logic
Core business logic MUST include comments that explain purpose, inputs, outputs, key decisions, and
the reason behind non-trivial steps. Important business flows MUST include structured, meaningful
logs with key input parameters, execution results, and error context. INFO is for normal flow, WARN
is for recoverable surprises, and ERROR is for failures that affect correctness or availability.
Hot paths MUST avoid excessive logging.

Rationale: Future maintainers need enough context to understand business behavior without reverse
engineering intent from code and logs.

### IV. Validation and Exception Discipline
Inputs MUST be validated at system boundaries and service entry points before business rules run.
Exceptions MUST NOT be swallowed. Error handling MUST distinguish business failures from system
failures, include safe contextual state, preserve stack traces where applicable, and avoid exposing
sensitive data. Messages MUST describe the business impact clearly enough for operators and
reviewers to act.

Rationale: Explicit validation and contextual failures reduce hidden data corruption and make
production issues diagnosable.

### V. Verifiable Incremental Delivery
Features MUST be planned and delivered as independently testable user stories, starting with the
highest-priority MVP slice. Each code change MUST include an appropriate verification path: automated
tests where practical, or documented manual validation when automation is not feasible. A task that
changes code is not complete until comments, logging, exception handling, and verification evidence
match the risk of the change.

Rationale: Incremental delivery keeps scope controlled while preserving confidence in correctness.

## Technical, Frontend, and Data Standards

Java and Spring code MUST use clear business-oriented method names, small focused methods, early
returns where they simplify flow, and framework-supported patterns before custom implementations.
Java classes MUST use PascalCase. Service interfaces MUST be named `I{Entity}Service`, for example
`ITodoService`. Mapper interfaces MUST be named `{Entity}Mapper`, for example `TodoMapper`.

Vue components MUST use `<script setup lang="ts">`. Frontend UI components MUST use Element Plus.
Todo-related API calls MUST be centralized in `api/todo.ts` so pages and components do not duplicate
request details.

Frontend and backend MUST communicate through RESTful APIs. API responses MUST use the unified
shape `{ code: 200, message: "success", data: ... }` for successful results, with equivalent
structured fields for failures that preserve business-safe error messages.

SQL MUST use explicit column lists, explicit join keys and cardinality assumptions, clear NULL and
time-boundary handling, and CTEs for complex logic. Data work MUST define input, transform, output,
idempotency, lineage, validation checks, and downstream impact. Reconciliation MUST include row
counts, distinct keys, aggregates, and diff queries for mismatches.

Production data changes MUST prevent partial writes and inconsistent states, support idempotent
retries, define rollback steps, and include monitoring for row count, freshness, and latency when
the feature affects production pipelines.

## Development Workflow and Quality Gates

Specifications MUST describe prioritized user stories, independent tests, edge cases, functional
requirements, measurable success criteria, assumptions, and any data entities involved.

Plans MUST include technology context, selected project structure, constitution gate results, and
justification for any complexity that violates these principles.

Task lists MUST group work by independently deliverable user story and include explicit tasks for
Controller -> Service -> Mapper placement, entity package placement, `@Transactional` write
operations, naming conventions, frontend Element Plus usage, centralized `api/todo.ts` calls,
RESTful contracts, unified response format, boundary validation, business comments, structured
logging, exception handling, and verification.

Reviews MUST check for consistency with existing style, minimal scope, layer separation, data safety,
and completion evidence. Any unresolved uncertainty MUST be captured as a clarification or TODO with
owner and impact before implementation proceeds.

## Governance

This constitution supersedes conflicting local practices for Spec Kit generated work in this
repository. AGENTS.md and feature plans may add stricter guidance, but they MUST NOT weaken these
principles.

Amendments MUST update this file and any dependent templates in the same change. Each amendment MUST
include a Sync Impact Report that lists version changes, principle changes, affected templates, and
deferred follow-ups.

Versioning follows semantic versioning. MAJOR increments are required for incompatible principle
removals or redefinitions. MINOR increments are required for new principles, new governance sections,
or materially expanded requirements. PATCH increments are for clarifications, typo fixes, and
non-semantic wording changes.

Compliance MUST be reviewed during `/speckit.plan`, `/speckit.tasks`, implementation, and code
review. Violations MUST be documented in the plan's Complexity Tracking section with the simpler
alternative considered and the reason it was rejected.

**Version**: 1.1.0 | **Ratified**: 2026-04-27 | **Last Amended**: 2026-04-27
