# 个人规划看板 API 接口设计文档

## 1. 长期计划模块 (PlanController)
**基础路径:** `/api/v1/user/plans`

| 接口说明 | 请求方法 | 路径 | 参数/请求体 | 返回值 (`data` 字段) |
| :--- | :---: | :--- | :--- | :--- |
| 获取计划列表 | GET | `/` | `?category=all|study...` (可选) | `List<PlanVO>` |
| 创建新计划 | POST | `/` | `PlanAddDTO` (title, desc, category, dueDate) | `Long` (计划ID) |
| 更新计划基础信息 | PUT | `/{id}` | `PlanUpdateDTO` (title, desc, category, dueDate) | `Boolean` |
| 调整计划进度 | PUT | `/{id}/progress`| `Integer progress` | `Boolean` |
| 修改计划状态 | PUT | `/{id}/status` | `String status` (active/completed/archived) | `Boolean` |
| 删除计划 | DELETE | `/{id}` | 无 | `Boolean` |

## 2. 每日任务模块 (TaskController)
**基础路径:** `/api/v1/user/tasks`

| 接口说明 | 请求方法 | 路径 | 参数/请求体 | 返回值 (`data` 字段) |
| :--- | :---: | :--- | :--- | :--- |
| 获取某日任务列表 | GET | `/` | `?date=YYYY-MM-DD` (缺省为今日) | `List<TaskVO>` |
| 新增每日任务 | POST | `/` | `TaskAddDTO` (text, priority, longTermPlanId) | `Long` (任务ID) |
| 切换任务完成状态 | PUT | `/{id}/toggle` | 无 (后端需同时记录 Activity 打卡) | `Boolean` |
| 删除任务 | DELETE | `/{id}` | 无 | `Boolean` |

## 3. 每日复盘模块 (ReflectionController)
**基础路径:** `/api/v1/user/reflections`

| 接口说明 | 请求方法 | 路径 | 参数/请求体 | 返回值 (`data` 字段) |
| :--- | :---: | :--- | :--- | :--- |
| 获取某日复盘数据 | GET | `/{date}` | 路径参数 `date` (YYYY-MM-DD) | `ReflectionVO` |
| 保存/更新复盘 | POST | `/` | `ReflectionSaveDTO` (date, goalsText, reflectionText) | `Boolean` |

## 4. 番茄钟与热力图数据模块 (ActivityController)
**基础路径:** `/api/v1/user/activities`

| 接口说明 | 请求方法 | 路径 | 参数/请求体 | 返回值 (`data` 字段) |
| :--- | :---: | :--- | :--- | :--- |
| 获取任务打卡热力图 | GET | `/heatmap` | `?year=YYYY` | `Map<String, Integer>` (Key为日期，Value为完成任务数) |
| 获取专注时长热力图 | GET | `/focus-heatmap`| `?year=YYYY` | `Map<String, Integer>` (Key为日期，Value为专注分钟数) |
| 记录番茄钟专注时长 | POST | `/focus` | `FocusLogDTO` (date, durationMinutes) | `Boolean` |

---
## 特别说明 (给 AI 的实现提示)：
1. **任务切换的副作用：** 当调用 `PUT /api/v1/user/tasks/{id}/toggle` 接口将任务标记为“已完成”时，后端不仅要更新 `daily_tasks` 表，还要在 `focus_records` 或对应的打卡表里记录一次活跃行为，以便热力图统计。
2. **RESTful 规范：** 请严格使用约定的路径和 HTTP 方法生成 Controller。