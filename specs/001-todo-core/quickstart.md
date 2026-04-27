# Quickstart: Todo Core

## Prerequisites

- MySQL is available.
- Backend dependencies include Spring Boot 3, MyBatis Plus, MySQL driver, and validation support.
- Frontend dependencies include Vue 3, Vite, Pinia, Element Plus, and an HTTP client wrapper.

## Database Setup

1. Create the `sys_todo` table using the SQL in [data-model.md](./data-model.md).
2. Confirm the table exists:

```sql
SELECT
  COUNT(1) AS table_count
FROM information_schema.tables
WHERE table_schema = DATABASE()
  AND table_name = 'sys_todo';
```

## Backend CRUD Verification

1. Create a todo with title, optional description, optional due time, and priority.
   - Expected: response shape is `{ code: 200, message: "success", data: ... }`.
   - Expected: returned status is `NOT_COMPLETED`.
2. Edit the todo title, description, due time, and priority.
   - Expected: returned fields match the update request.
3. Mark the todo completed.
   - Expected: returned status is `COMPLETED`.
4. Delete the todo.
   - Expected: delete returns success and list APIs no longer include the todo.
5. Attempt invalid operations.
   - Missing title or invalid priority returns a business-safe error.
   - Missing todo id returns a not-found business error.

## List, Filter, and Pagination Verification

1. Seed at least 12 active todo rows with mixed status and priority.
2. Request page 1 with default page size.
   - Expected: at most 10 rows are returned.
3. Filter by `NOT_COMPLETED`.
   - Expected: all returned rows have `status = NOT_COMPLETED`.
4. Filter by `HIGH`.
   - Expected: all returned rows have `priority = HIGH`.
5. Filter by both `NOT_COMPLETED` and `HIGH`.
   - Expected: all returned rows satisfy both filters.
6. Move to page 2 with the same filters.
   - Expected: filters are preserved and no duplicate row appears from page 1.

## Frontend Verification

1. Open the todo list page.
2. Create a todo through the Element Plus form dialog.
3. Edit the todo through the same form flow.
4. Mark it completed.
5. Delete it after confirmation.
6. Use status and priority filters, then paginate.

## Rollback

For development data, rollback by dropping the feature table:

```sql
DROP TABLE IF EXISTS sys_todo;
```

For production-like data, rollback application deployment first, then preserve `sys_todo` for
inspection unless an approved data rollback plan exists.

## Implementation Verification Record

### Backend Tests

Command attempted on 2026-04-27:

```powershell
$env:JAVA_HOME='D:\Program Files\Java\jdk-21'
$env:Path="$env:JAVA_HOME\bin;$env:Path"
mvn test
```

Result: passed. Maven ran on Java 21.0.7 with 18 tests, 0 failures, 0 errors, and 0 skipped.

### Frontend Tests

Commands attempted on 2026-04-27:

```powershell
npm install
npm test -- --runInBand
```

Result: `npm test` was blocked because dependencies were not installed; `npm install` timed out
on the first attempt. A second `npm install` reached dependency installation but failed while
validating `node_modules/@esbuild/win32-x64/esbuild.exe` with `EFTYPE` on Node.js v24.14.0. Re-run
after clearing npm cache or using a supported Node.js LTS installation, then run `npm test`.

### Manual CRUD Validation

Not executed in this environment because frontend dependency installation is blocked by the local
Node/esbuild toolchain state above.
