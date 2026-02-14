# 个人规划看板 (Page Planner)

一个基于 Spring Boot 3 的全栈个人规划管理系统，帮助用户管理长期计划、每日任务、每日复盘，并通过热力图可视化专注时长和任务完成情况。采用极简主义设计风格，提供流畅的单页应用体验。

## ✨ 核心功能

### 后端功能
- **长期计划管理**：创建和跟踪长期目标，支持分类、进度管理、状态切换
- **每日任务**：管理每日待办事项，可关联长期计划，支持优先级设置
- **每日复盘**：记录每日目标和反思，培养复盘习惯
- **专注时长追踪**：记录番茄钟专注时长，生成年度热力图
- **任务完成热力图**：可视化展示全年任务完成情况
- **JWT 身份认证**：安全的用户认证和授权机制

### 前端特性
- **极简主义设计**：采用 Minimalist 设计风格，点状背景和粒子动效
- **单页应用**：纯前端 JavaScript 实现，无需额外框架
- **响应式布局**：使用 Tailwind CSS + DaisyUI 组件库
- **GitHub 风格热力图**：可视化展示全年任务完成和专注时长
- **番茄钟计时器**：内置可配置的番茄工作法计时器
- **智能日期处理**：凌晨 4 点前视为前一天（适合夜猫子）
- **本地存储**：JWT Token 和计时器设置持久化

## 🛠️ 技术栈

### 后端
- **核心框架**：Spring Boot 3.5.10
- **开发语言**：Java 21
- **数据库**：MySQL 8.0+
- **ORM 框架**：MyBatis-Plus 3.5.14
- **身份认证**：JWT (jjwt 0.12.6)
- **参数校验**：Jakarta Validation
- **API 文档**：SpringDoc OpenAPI 2.7.0 (Swagger UI)
- **工具库**：Lombok

### 前端
- **UI 框架**：Tailwind CSS 3.x + DaisyUI 4.12.14
- **开发方式**：原生 JavaScript (Vanilla JS)
- **HTTP 请求**：Fetch API
- **设计风格**：Minimalist Design (极简主义)
- **图标**：SVG 内联图标
- **存储**：LocalStorage (JWT Token 持久化)

## 📋 前置要求

- JDK 21+
- Maven 3.6+
- MySQL 8.0+

## 🚀 快速开始

### 1. 克隆项目

```bash
git clone <repository-url>
cd page_planner
```

### 2. 配置数据库

创建数据库：

```sql
CREATE DATABASE page_planner CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

创建本地配置文件 `src/main/resources/application-local.yml`：

```yaml
spring:
  datasource:
    username: your_username
    password: your_password
```

> 注意：`application-local.yml` 已加入 `.gitignore`，不会被提交到版本控制

### 3. 运行项目

使用 Maven 运行：

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

或在 IDE 中运行，设置 VM Options：

```
-Dspring.profiles.active=local
```

### 4. 访问应用

启动成功后：

**访问前端页面**：
```
http://localhost:8080/page_login.html      # 登录/注册页面
http://localhost:8080/page_planner_pro.html # 主应用页面（需登录）
```

**访问 API 文档**：
```
http://localhost:8080/swagger-ui.html
```

### 5. 使用流程

1. 访问登录页面，注册新账号或登录
2. 登录成功后会自动跳转到主应用页面
3. JWT Token 会自动保存在浏览器 LocalStorage 中
4. 开始使用长期计划、每日任务、复盘和番茄钟功能

## 📁 项目结构

```
src/main/
├── java/com/nearlone/page_planner/
│   ├── common/                 # 公共组件
│   │   ├── config/            # 配置类 (MyBatis-Plus, WebMvc, OpenAPI)
│   │   ├── exception/         # 全局异常处理
│   │   ├── interceptor/       # JWT 拦截器
│   │   ├── result/            # 统一返回结果封装
│   │   └── utils/             # 工具类 (JWT)
│   ├── user/                  # 用户模块
│   │   ├── controller/        # 用户注册、登录接口
│   │   ├── service/           # 用户业务逻辑
│   │   ├── mapper/            # 用户数据访问
│   │   └── pojo/              # 用户实体、DTO、VO
│   ├── plan/                  # 长期计划模块
│   │   ├── controller/        # 计划 CRUD 接口
│   │   ├── service/           # 计划业务逻辑
│   │   ├── mapper/            # 计划数据访问
│   │   └── pojo/              # 计划实体、DTO、VO
│   ├── task/                  # 每日任务模块
│   │   ├── controller/        # 任务 CRUD 接口
│   │   ├── service/           # 任务业务逻辑
│   │   ├── mapper/            # 任务数据访问
│   │   └── pojo/              # 任务实体、DTO、VO
│   ├── reflection/            # 每日复盘模块
│   │   ├── controller/        # 复盘接口
│   │   ├── service/           # 复盘业务逻辑
│   │   ├── mapper/            # 复盘数据访问
│   │   └── pojo/              # 复盘实体、DTO、VO
│   └── activity/              # 活动追踪模块
│       ├── controller/        # 热力图数据接口
│       ├── service/           # 活动统计逻辑
│       ├── mapper/            # 活动数据访问
│       └── pojo/              # 活动实体、DTO、VO
└── resources/
    ├── static/                # 前端静态资源
    │   ├── page_login.html    # 登录/注册页面 (342 行)
    │   └── page_planner_pro.html # 主应用页面 (1284 行)
    ├── application.yml        # 主配置文件
    └── application-local.yml  # 本地配置 (gitignored)
```

## 🎨 前端页面说明

### 登录页面 (`page_login.html`)
- 用户注册和登录功能
- 密码可见性切换
- 表单验证和错误提示
- 登录成功后自动跳转到主应用
- JWT Token 自动存储到 LocalStorage

### 主应用页面 (`page_planner_pro.html`)
采用极简主义设计，包含以下功能模块：

**1. 长期计划管理**
- 创建、编辑、删除长期计划
- 支持分类筛选（学习、工作、健康、财务等）
- 进度条可视化和拖拽调整
- 状态管理（进行中/已完成/已归档）
- 截止日期提醒（逾期/临近提醒）

**2. 每日任务**
- 添加、完成、删除每日任务
- 优先级设置（P0/P1/P2/P3）
- 关联长期计划
- 任务完成状态切换

**3. 每日复盘**
- 记录每日目标
- 撰写每日反思
- 自动保存到服务器

**4. 番茄钟计时器**
- 可配置工作时长和休息时长
- 开始/暂停/重置功能
- 设置持久化到 LocalStorage
- 完成后自动记录专注时长

**5. 热力图可视化**
- GitHub 风格的年度热力图
- 任务完成热力图（显示每日完成任务数）
- 专注时长热力图（显示每日专注分钟数）
- 悬停显示详细数据

**设计特色**：
- 点状背景网格
- 粒子浮动动效
- 流畅的过渡动画
- 响应式布局
- 无框架纯 JavaScript 实现

## 🔌 API 接口

### 路由规范

- `/api/v1/public/*` - 公开接口（注册、登录）
- `/api/v1/user/*` - 用户接口（需要 JWT 认证）
- `/api/v1/admin/*` - 管理员接口（预留）

### 主要接口模块

#### 1. 用户模块 (`/api/v1/public/users`)
- `POST /register` - 用户注册
- `POST /login` - 用户登录

#### 2. 长期计划 (`/api/v1/user/plans`)
- `GET /` - 获取计划列表（支持分类筛选）
- `POST /` - 创建新计划
- `PUT /{id}` - 更新计划信息
- `PUT /{id}/progress` - 调整计划进度
- `PUT /{id}/status` - 修改计划状态
- `DELETE /{id}` - 删除计划

#### 3. 每日任务 (`/api/v1/user/tasks`)
- `GET /` - 获取指定日期的任务列表
- `POST /` - 新增每日任务
- `PUT /{id}/toggle` - 切换任务完成状态
- `DELETE /{id}` - 删除任务

#### 4. 每日复盘 (`/api/v1/user/reflections`)
- `GET /{date}` - 获取指定日期的复盘数据
- `POST /` - 保存/更新复盘

#### 5. 活动追踪 (`/api/v1/user/activities`)
- `GET /heatmap` - 获取任务完成热力图
- `GET /focus-heatmap` - 获取专注时长热力图
- `POST /focus` - 记录番茄钟专注时长

详细接口文档请参考 `api-design.md` 或访问 Swagger UI。

## 🔐 身份认证

项目使用 JWT 进行身份认证：

1. 用户在登录页面输入用户名和密码
2. 后端验证成功后返回 JWT Token
3. 前端自动将 Token 保存到 LocalStorage
4. 后续所有请求在 Header 中携带 Token：
   ```
   Authorization: Bearer {token}
   ```
5. `JwtInterceptor` 拦截 `/api/v1/user/*` 请求，解析 Token 并提取 `userId`
6. 所有业务操作基于 `userId` 进行数据隔离，确保用户数据安全

**前端 Token 管理**：
- 登录成功：`localStorage.setItem('jwt_token', token)`
- 请求携带：`headers['Authorization'] = 'Bearer ' + token`
- 退出登录：`localStorage.removeItem('jwt_token')`
- Token 失效：自动跳转登录页面

## 🧪 测试

运行所有测试：

```bash
./mvnw test
```

运行指定测试类：

```bash
./mvnw test -Dtest=ClassName
```

运行指定测试方法：

```bash
./mvnw test -Dtest=ClassName#methodName
```

## 📦 构建部署

构建项目：

```bash
./mvnw clean package
```

生成的 JAR 文件位于 `target/page_planner-0.0.1-SNAPSHOT.jar`

运行 JAR：

```bash
java -jar target/page_planner-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

## 🔧 开发规范

### 分层架构

项目采用标准的四层架构：

- **Controller 层**：接收请求参数，调用 Service，返回统一格式的 `Result<T>`
- **Service 层**：业务逻辑处理，数据转换（Entity ↔ VO）
- **Mapper 层**：数据访问，继承 MyBatis-Plus 的 `BaseMapper<T>`
- **POJO 层**：
  - Entity：数据库实体类
  - DTO：接收前端请求参数
  - VO：返回给前端的数据对象

### 关键约定

1. **依赖注入**：使用构造器注入（配合 Lombok 的 `@RequiredArgsConstructor`）
2. **参数校验**：使用 Jakarta Validation 注解，不在代码中手写校验逻辑
3. **数据查询**：优先使用 MyBatis-Plus Lambda 表达式，避免硬编码字段名
4. **数据隔离**：所有用户数据操作必须带上 `userId` 参数
5. **实体转换**：禁止直接返回 Entity，必须转换为 VO
6. **类型使用**：使用包装类型（Long、Integer）而非基本类型

详细开发规范请参考 `SKILL.md` 和 `CLAUDE.md`。

## 📝 配置说明

### 后端配置

**MyBatis-Plus 配置**：
- 驼峰命名自动转换下划线
- 逻辑删除字段：`deleted`（0=未删除，1=已删除）
- SQL 日志输出到控制台

**时区配置**：
- 应用时区：GMT+8（东八区）
- 日期格式：`yyyy-MM-dd HH:mm:ss`

### 前端配置

**API 基础路径**：
前端默认连接到 `http://localhost:8080`，如需修改请编辑 `page_planner_pro.html` 中的 `BASE_URL` 常量：
```javascript
const BASE_URL = 'http://localhost:8080'; // 第 584 行
```

**智能日期处理**：
前端实现了"逻辑日"概念，凌晨 4 点前视为前一天，适合夜间工作者：
```javascript
// 凌晨 4:00 之前，系统认为还是"昨天"
now.setHours(now.getHours() - 4);
```

**番茄钟设置**：
- 默认工作时长：25 分钟
- 默认休息时长：5 分钟
- 设置保存在 LocalStorage 中，刷新页面不丢失

## 🎯 使用技巧

1. **快速添加任务**：在每日任务输入框中输入后按回车即可快速添加
2. **进度调整**：长期计划的进度条支持拖拽调整，也可以点击展开精确输入
3. **分类筛选**：点击长期计划上方的分类按钮可快速筛选不同类别的计划
4. **热力图查看**：悬停在热力图方块上可查看当天的详细数据
5. **番茄钟专注**：完成一个番茄钟后，专注时长会自动记录到热力图中
6. **夜猫子模式**：凌晨 4 点前的任务会自动归入前一天，无需担心跨日问题

## 📚 项目文档

本项目包含完整的开发文档，帮助理解项目架构和开发流程：

### 核心文档

| 文档名称 | 说明 | 用途 |
|---------|------|------|
| **SKILL.md** | 后端开发规范文档 | 本项目使用 Claude Code (Sonnet 4.5) 基于该 Skill 文档完成基础开发，包含分层架构、命名规范、MyBatis-Plus 最佳实践等 |
| **CLAUDE.md** | AI 辅助开发指南 | 为 Claude Code 提供项目架构说明、构建命令、关键业务逻辑等上下文信息 |
| **api-design.md** | API 接口设计文档 | 利用 Gemini 2.0 Flash Thinking 完成的初期接口设计方案，定义了 RESTful API 规范和数据结构 |
| **接口文档.md** | 最终接口文档 | 实际实现的完整 API 接口文档，包含请求参数、返回值、业务逻辑说明 |
| **db-schema.sql** | 数据库建表脚本 | MySQL 数据库表结构定义，包含用户、计划、任务、复盘、活动记录等核心表 |
| **LOCAL_CONFIG_README.md** | 本地配置说明 | 本地开发环境配置指南，包含数据库连接配置和多环境配置说明 |

### 开发工作流

本项目采用 AI 辅助开发模式，开发流程如下：

1. **需求分析** → 使用 Gemini 2.0 Flash Thinking 进行接口设计（`api-design.md`）
2. **规范制定** → 编写后端开发规范（`SKILL.md`）
3. **AI 开发** → Claude Code (Sonnet 4.5) 基于规范文档完成代码实现
4. **文档完善** → 整理最终接口文档（`接口文档.md`）和项目说明（`CLAUDE.md`）

这种开发模式充分利用了 AI 的能力，提高了开发效率和代码质量。

## 📄 许可证

本项目仅供学习使用。

## 👨‍💻 作者

Nearlone

## 📸 项目截图

![image-20260215021957479](F:\coding\java\learning\projects\page_planner\README.assets\image-20260215021957479.png)

![image-20260215022013983](F:\coding\java\learning\projects\page_planner\README.assets\image-20260215022013983.png)

![image-20260215022028013](F:\coding\java\learning\projects\page_planner\README.assets\image-20260215022028013.png)

###### **主要界面**：

- 登录/注册页面：简洁的认证界面
- 长期计划看板：卡片式展示，支持分类和进度管理
- 每日任务列表：清晰的任务管理，支持优先级标识
- 每日复盘区域：记录目标和反思
- 番茄钟计时器：可配置的专注计时工具
- GitHub 风格热力图：可视化全年活动数据

---

如有问题或建议，欢迎提交 Issue 或 Pull Request。
