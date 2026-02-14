---
name: backend-planner-development
description: 后端开发规范，涵盖目录结构、分层架构（Controller/Service/Mapper）、依赖注入、MyBatis-Plus 最佳实践。当进行后端开发、编写 Java 代码、或设计 RESTful API 时使用。
related_skills:
  - api-interface-design
  - spring-boot-best-practices
  - mybatis-plus-usage
token_estimate: 2500
---

# 个人规划看板后端开发规范

## Quick Reference

```text
核心模块：user(用户与鉴权) | plan(长期计划) | task(每日任务) | focus(专注热力图)
四层架构：controller(接口) → service(业务) → mapper(数据访问) → pojo(实体/DTO/VO)
包命名：com.planner.backend.<module>
API 路由前缀：/api/v1/public/*(访客公开) | /api/v1/user/*(普通用户) | /api/v1/admin/*(博主特权)
```

### 最简示例 (Spring Boot 3 + SpringDoc)

```java
// Controller 示例（使用构造器注入）
@RestController
@RequestMapping("/api/v1/user/plans")
@Tag(name = "长期计划接口", description = "处理用户的长期目标与计划")
@RequiredArgsConstructor
public class PlanController {

    private final PlanService planService;

    @GetMapping("/list")
    @Operation(summary = "获取当前用户的长期计划列表")
    public Result<List<PlanVO>> listPlans(
            @RequestAttribute("userId") Long userId,
            @RequestParam(required = false) String category) {
        return Result.success(planService.getUserPlans(userId, category));
    }
    
    @PostMapping("/create")
    @Operation(summary = "创建长期计划")
    public Result<Long> createPlan(
            @RequestAttribute("userId") Long userId,
            @Validated @RequestBody PlanAddDTO dto) {
        return Result.success(planService.createPlan(userId, dto));
    }
}
```

## When to Use
- 创建新模块或添加新 Controller API
- 编写 Java 后端业务逻辑
- 设计数据库交互 (MyBatis-Plus) 和数据返回结构

## 项目架构与包规范

```text
src/main/java/com/planner/backend/
├── common/             # 公共组件
│   ├── exception/      # 全局异常处理 (GlobalExceptionHandler)
│   ├── result/         # 统一返回结果封装 (Result<T>)
│   └── config/         # 各种配置类 (WebMvcConfig, MyBatisPlusConfig)
├── user/               # 用户鉴权模块 (按业务领域划分包)
├── plan/               # 长期计划模块
│   ├── controller/     # 接口层 - 对外暴露 RESTful API
│   ├── service/        # 业务逻辑层 - 接口与 impl 实现
│   ├── mapper/         # 数据访问层 - 继承 BaseMapper<T>
│   └── pojo/           # 数据模型
│       ├── entity/     # 数据库实体类 (与 DB 严格对应)
│       ├── dto/        # 请求参数接收对象 (如 PlanAddDTO)
│       └── vo/         # 响应数据展示对象 (如 PlanDetailVO)
└── task/               # 每日任务模块
```

## 核心开发标准

### 1. API 定义规范 (Spring MVC)
- 强制使用 `@RestController` 和具体的动词注解 (`@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`)。
- URL 路径必须是全小写，多个单词用中划线 `-` 分隔，采用复数形式（如 `/api/v1/user/daily-tasks`）。
- 接口必须包裹在 `Result<T>` 统一返回类中。

### 2. Swagger / SpringDoc 文档
- Controller 类必须添加 `@Tag(name = "xxx")`。
- 方法必须添加 `@Operation(summary = "xxx")`。
- DTO 和 VO 类的属性必须添加 `@Schema(description = "xxx")`。

### 3. 参数校验 (Validation)
- 严禁在 Controller 内部手写 `if (param == null)` 进行基础校验。
- 必须使用 `@Validated` 和 `jakarta.validation.constraints.*` 注解（如 `@NotBlank`, `@NotNull`, `@Size`）在 DTO 中完成基础校验。

### 4. 数据操作 (MyBatis-Plus)
- 优先使用 MyBatis-Plus 提供的 `IService` 和 `BaseMapper` 内置方法（如 `save`, `list`, `lambdaQuery()`）。
- 复杂的多表联查允许在 Mapper.xml 中手写 SQL，但单表的增删改查强制使用 Lambda 表达式构建器，避免硬编码字段名。

### 5. 权限与上下文逻辑
- 从请求 Header 的 JWT Token 中解析出 `userId`，通过拦截器 (Interceptor) 存入 Request 属性或 `ThreadLocal` 中。
- 业务层 (Service) 的增删改查方法，**必须**带上 `userId` 参数进行隔离查询，严禁出现越权访问。

## 方法命名约定

| 操作 | Service层命名前缀 | Controller层命名前缀 |
|------|---------|---------|
| 查询单条 | `get*`, `find*` | `get*`, `detail*` |
| 查询列表 | `list*`, `query*` | `list*`, `search*` |
| 创建 | `create*`, `save*`, `add*` | `create*`, `add*` |
| 修改 | `update*`, `modify*` | `update*`, `edit*` |
| 删除 | `delete*`, `remove*` | `delete*`, `remove*` |

## 🚫 强制红线 (Checklist)
- [ ] 实体类 (Entity) 绝对不能直接返回给前端，必须转换为 VO。
- [ ] Controller 层只做参数传递和返回值包装，核心业务逻辑必须下沉到 Service 层。
- [ ] 所有类属性必须使用对象类型（如 `Long`, `Integer`），禁用基础类型（如 `long`, `int`）以避免默认值导致 MyBatis 更新异常。
- [ ] 必须通过构造器注入依赖（推荐使用 Lombok 的 `@RequiredArgsConstructor`），禁止使用 `@Autowired` 字段注入。