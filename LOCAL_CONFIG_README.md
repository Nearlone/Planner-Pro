# 本地开发配置说明

## 配置文件结构

本项目采用多环境配置方式：

- `application.yml` - 主配置文件，包含通用配置
- `application-local.yml` - 本地开发环境配置文件（已加入.gitignore）

## 本地开发配置

### 数据库配置
在 `src/main/resources/application-local.yml` 中配置您的本地数据库连接信息：

```yaml
spring:
  datasource:
    username: your_username
    password: your_password
```

### 启动应用

使用本地配置文件启动应用：

```bash
# Maven方式
mvn spring-boot:run -Dspring-boot.run.profiles=local

# 或者直接运行jar包
java -jar target/page_planner-0.0.1-SNAPSHOT.jar --spring.profiles.active=local

# 在IDE中运行时，在VM Options中添加：
-Dspring.profiles.active=local
```

## 注意事项

1. `application-local.yml` 已被加入 `.gitignore`，不会被提交到版本控制
2. 团队成员需要各自维护自己的本地配置文件
3. 生产环境应使用其他配置文件（如application-prod.yml）

## 敏感信息保护

以下文件类型已被加入 `.gitignore`：
- 本地配置文件 (`application-local.*`)
- 环境变量文件 (`.env*`)
- 数据库脚本文件 (`*.sql`)
- IDE配置文件
- 编译输出目录