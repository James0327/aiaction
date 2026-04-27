# Data Model: Todo Core

## Entity: Todo

**Purpose**: Represents one task the user wants to track.

### Fields

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| id | BIGINT | Yes | Unique todo identifier |
| title | VARCHAR(100) | Yes | Short todo title |
| description | VARCHAR(1000) | No | Optional todo details |
| due_time | DATETIME | No | Optional due date/time |
| priority | VARCHAR(20) | Yes | `HIGH`, `MEDIUM`, or `LOW` |
| status | VARCHAR(20) | Yes | `NOT_COMPLETED` or `COMPLETED` |
| deleted | TINYINT | Yes | Soft-delete marker: `0` active, `1` deleted |
| created_at | DATETIME | Yes | Creation timestamp |
| updated_at | DATETIME | Yes | Last update timestamp |

### Validation Rules

- `title` must be non-blank after trimming and must not exceed 100 characters.
- `description` may be null or blank and must not exceed 1000 characters when provided.
- `priority` must be one of `HIGH`, `MEDIUM`, `LOW`.
- `status` must be one of `NOT_COMPLETED`, `COMPLETED`.
- New rows default to `NOT_COMPLETED` and `deleted = 0`.
- Reopening completed items is out of scope for this feature.
- Deleted rows must not appear in detail, list, filter, or pagination results.

### State Transitions

```text
NOT_COMPLETED -> COMPLETED
```

`COMPLETED -> NOT_COMPLETED` is intentionally out of scope for this feature.

## SQL Structure

```sql
CREATE TABLE sys_todo (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT 'Todo primary key',
  title VARCHAR(100) NOT NULL COMMENT 'Todo title',
  description VARCHAR(1000) NULL COMMENT 'Todo description',
  due_time DATETIME NULL COMMENT 'Todo due date and time',
  priority VARCHAR(20) NOT NULL COMMENT 'Priority: HIGH, MEDIUM, LOW',
  status VARCHAR(20) NOT NULL DEFAULT 'NOT_COMPLETED' COMMENT 'Status: NOT_COMPLETED, COMPLETED',
  deleted TINYINT NOT NULL DEFAULT 0 COMMENT 'Soft delete flag: 0 active, 1 deleted',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Created time',
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Updated time',
  PRIMARY KEY (id),
  KEY idx_sys_todo_status_priority_deleted_created (deleted, status, priority, created_at, id),
  KEY idx_sys_todo_priority_deleted_created (deleted, priority, created_at, id),
  KEY idx_sys_todo_status_deleted_created (deleted, status, created_at, id),
  CONSTRAINT chk_sys_todo_priority CHECK (priority IN ('HIGH', 'MEDIUM', 'LOW')),
  CONSTRAINT chk_sys_todo_status CHECK (status IN ('NOT_COMPLETED', 'COMPLETED')),
  CONSTRAINT chk_sys_todo_deleted CHECK (deleted IN (0, 1))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Todo items';
```

## Query Patterns

### List With Filters

Use explicit columns and stable ordering:

```sql
SELECT
  id,
  title,
  description,
  due_time,
  priority,
  status,
  created_at,
  updated_at
FROM sys_todo
WHERE deleted = 0
  AND (:status IS NULL OR status = :status)
  AND (:priority IS NULL OR priority = :priority)
ORDER BY created_at DESC, id DESC
LIMIT :page_size OFFSET :offset;
```

### Count for Pagination

```sql
SELECT
  COUNT(1) AS total_count
FROM sys_todo
WHERE deleted = 0
  AND (:status IS NULL OR status = :status)
  AND (:priority IS NULL OR priority = :priority);
```

### Reconciliation Checks

```sql
SELECT
  COUNT(1) AS active_count,
  COUNT(DISTINCT id) AS active_distinct_ids
FROM sys_todo
WHERE deleted = 0;
```

```sql
SELECT
  priority,
  status,
  COUNT(1) AS item_count
FROM sys_todo
WHERE deleted = 0
GROUP BY priority, status;
```

## Notes

- No joins are required for this feature; join cardinality risk is not present.
- NULL handling is explicit for `description` and `due_time`.
- Indexes prioritize the required status/priority filters and stable pagination.
