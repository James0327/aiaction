# Feature Specification: Todo Core

**Feature Branch**: `001-todo-core`  
**Created**: 2026-04-27  
**Status**: Draft  
**Input**: User description: "我需要开发一个待办事项系统的核心功能。1. 用户可以创建待办事项，包含标题、描述、截止时间、优先级（高/中/低）。2. 用户可以更新事项状态（未完成 -> 已完成）或编辑内容。3. 用户可以删除事项。4. 列表页需要支持按状态（全部/未完成/已完成）和优先级进行筛选。5. 列表需要分页展示，每页默认显示 10 条。"

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Create Todo Item (Priority: P1)

用户可以记录一个新的待办事项，填写标题、描述、截止时间和优先级，保存后可在待办列表中看到该事项。

**Why this priority**: 创建事项是待办系统的核心入口；没有创建能力，后续状态更新、删除、筛选和分页都无法提供业务价值。

**Independent Test**: 从空列表开始创建一个标题、描述、截止时间和优先级完整的待办事项，保存后列表中出现该事项，状态默认为未完成，字段内容与输入一致。

**Acceptance Scenarios**:

1. **Given** 用户位于创建待办事项入口，**When** 用户填写有效标题、描述、截止时间和优先级并保存，**Then** 系统创建一条未完成的待办事项并在列表中展示。
2. **Given** 用户尝试创建待办事项，**When** 标题为空或优先级未选择，**Then** 系统阻止保存并提示需要补充必填信息。
3. **Given** 用户创建待办事项时未填写描述，**When** 其他必填信息有效并保存，**Then** 系统允许创建事项并将描述记录为空。

---

### User Story 2 - Update Todo Item (Priority: P2)

用户可以将待办事项从未完成更新为已完成，也可以编辑事项的标题、描述、截止时间和优先级。

**Why this priority**: 更新状态和内容是待办事项生命周期的核心能力，支持用户持续维护真实任务进展。

**Independent Test**: 基于一条已存在的未完成事项，将其标记为已完成，并再次编辑标题、描述、截止时间或优先级；列表与详情中展示最新状态和内容。

**Acceptance Scenarios**:

1. **Given** 列表中存在一条未完成事项，**When** 用户将其标记为已完成，**Then** 该事项状态变为已完成，并在已完成筛选结果中出现。
2. **Given** 列表中存在一条待办事项，**When** 用户修改标题、描述、截止时间或优先级并保存，**Then** 系统保留该事项并展示更新后的内容。
3. **Given** 用户编辑事项内容，**When** 修改后的标题为空，**Then** 系统阻止保存并提示标题为必填项。

---

### User Story 3 - Delete Todo Item (Priority: P3)

用户可以删除不再需要的待办事项，删除后该事项不再出现在列表、筛选结果或分页结果中。

**Why this priority**: 删除能力让用户清理无效或误建事项，保持列表可管理。

**Independent Test**: 创建一条待办事项后删除它，刷新列表并切换筛选条件，该事项均不再出现。

**Acceptance Scenarios**:

1. **Given** 列表中存在一条待办事项，**When** 用户确认删除该事项，**Then** 系统移除该事项并从当前列表中消失。
2. **Given** 用户触发删除操作，**When** 用户取消确认，**Then** 系统保留该事项且内容不变。

---

### User Story 4 - Filter and Paginate Todo List (Priority: P4)

用户可以在列表页按状态和优先级筛选待办事项，并通过分页浏览结果；默认每页展示 10 条。

**Why this priority**: 筛选和分页提升列表可用性，在事项数量增长后仍能快速定位目标事项。

**Independent Test**: 准备多条不同状态和优先级的事项，分别切换状态筛选、优先级筛选和分页；列表仅展示符合条件的事项，每页最多 10 条。

**Acceptance Scenarios**:

1. **Given** 列表中同时存在未完成和已完成事项，**When** 用户选择未完成筛选，**Then** 列表仅展示未完成事项。
2. **Given** 列表中存在高、中、低不同优先级事项，**When** 用户选择高优先级筛选，**Then** 列表仅展示高优先级事项。
3. **Given** 筛选结果超过 10 条，**When** 用户打开列表第一页，**Then** 系统默认最多展示 10 条，并允许用户进入下一页。
4. **Given** 用户同时选择状态和优先级筛选，**When** 列表刷新，**Then** 系统仅展示同时满足两个筛选条件的事项。

### Edge Cases

- 创建或编辑时标题为空、仅包含空白字符或超过允许长度时，系统必须阻止保存并给出清晰提示。
- 截止时间早于当前时间时，系统允许保存，但必须仍清晰展示该事项为已过期或截止时间已过。
- 用户删除事项后，当前分页页码超出剩余页数时，系统必须回到最后一个有效页或上一页。
- 当前筛选条件没有匹配事项时，系统必须展示空列表状态，而不是错误状态。
- 用户在分页后切换筛选条件时，系统必须从筛选结果第一页开始展示。
- 用户编辑或删除的事项已不存在时，系统必须提示事项不存在或已被删除，并刷新列表。

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: System MUST allow users to create a todo item with title, description, due date/time, and priority.
- **FR-002**: System MUST require title and priority when creating or editing a todo item.
- **FR-003**: System MUST support exactly three priority values: high, medium, and low.
- **FR-004**: System MUST assign newly created todo items the default status "not completed".
- **FR-005**: System MUST allow users to change a todo item status from "not completed" to "completed".
- **FR-006**: System MUST allow users to edit title, description, due date/time, and priority of an existing todo item.
- **FR-007**: System MUST allow users to delete an existing todo item after user confirmation.
- **FR-008**: System MUST provide a list view containing todo title, status, priority, and due date/time for each item.
- **FR-009**: System MUST allow users to filter list results by status: all, not completed, or completed.
- **FR-010**: System MUST allow users to filter list results by priority: all, high, medium, or low.
- **FR-011**: System MUST combine status and priority filters when both are selected.
- **FR-012**: System MUST paginate list results with a default page size of 10 items.
- **FR-013**: System MUST preserve selected filters while users move between pages.
- **FR-014**: System MUST reset pagination to the first page when filter criteria change.
- **FR-015**: System MUST show an empty-state message when no todo items match the current filters.
- **FR-016**: System MUST validate boundary inputs and return clear business-safe errors for invalid create, update, delete, and list operations.
- **FR-017**: System MUST record meaningful business logs for todo creation, update, completion, deletion, filtering, and pagination outcomes.

### Key Entities *(include if feature involves data)*

- **Todo Item**: Represents one task the user wants to track. Key attributes include unique identifier, title, description, due date/time, priority, status, created time, and last updated time.
- **Priority**: Represents the urgency level of a todo item. Allowed values are high, medium, and low.
- **Status**: Represents completion state. Allowed values are not completed and completed.
- **Todo List Query**: Represents current list criteria, including status filter, priority filter, page number, and page size.
- **Data Safety Notes**: Todo identifiers must be unique. Deletes must remove the item from all list results. List pagination must avoid duplicate or missing items within the same filtered result set.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 95% of users can create a complete todo item in under 1 minute during usability validation.
- **SC-002**: 95% of users can mark an existing todo item as completed in under 15 seconds.
- **SC-003**: 95% of users can locate high-priority unfinished todo items in under 10 seconds when such items exist.
- **SC-004**: A list containing 50 todo items is browsable through pagination without duplicate items appearing across pages for the same filter criteria.
- **SC-005**: 100% of invalid create or edit attempts for missing required fields are blocked with a clear user-facing message.
- **SC-006**: After deletion, the removed todo item no longer appears in any status or priority filtered list.

## Assumptions

- The feature serves a single user's todo list; multi-user sharing, assignment, and permissions are outside the scope of this core feature.
- Title is mandatory; description is optional.
- Priority is mandatory and limited to high, medium, and low.
- New items are created as not completed by default.
- Status update scope is limited to not completed -> completed; reopening a completed item is outside the current requested scope.
- Default list page size is 10 items. Changing page size is outside the current requested scope.
- If no sort order is specified, list results are shown in a stable default order suitable for task review.
