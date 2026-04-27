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

-- Reconciliation query after migration and seed data:
-- SELECT COUNT(1) AS active_count, COUNT(DISTINCT id) AS active_distinct_ids
-- FROM sys_todo
-- WHERE deleted = 0;

-- Development rollback:
-- DROP TABLE IF EXISTS sys_todo;

