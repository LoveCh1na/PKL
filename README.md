# PKL - Spring Boot Project

A Spring Boot 3.x project with JPA and MyBatis support.

## Tech Stack

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- MyBatis 3.0.3
- H2 Database (dev) / MySQL (prod)
- Lombok

## Project Structure

```
src/main/java/com/pkl/
├── PklApplication.java          # 启动类
├── common/                      # 公共组件
│   └── ApiResult.java           # 统一响应封装
├── config/                      # 配置类
├── controller/                  # REST Controller
├── service/                     # 业务层
│   └── impl/
├── repository/                  # 数据访问层
├── entity/                      # 实体类
├── dto/                         # 数据传输对象
├── vo/                          # 视图对象
└── exception/                   # 异常处理

src/main/resources/
├── application.yml              # 主配置
├── application-dev.yml          # 开发环境
├── application-prod.yml         # 生产环境
└── mapper/                      # MyBatis XML
```

## Quick Start

```bash
# 开发环境运行
mvn spring-boot:run

# 打包
mvn clean package

# 运行 JAR
java -jar target/pkl-0.0.1-SNAPSHOT.jar
```

## API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | /health | 健康检查 |
| GET | /users | 获取用户列表 |
| GET | /users/{id} | 获取单个用户 |
| POST | /users | 创建用户 |
| DELETE | /users/{id} | 删除用户 |

## H2 Console (Dev)

开发环境下可访问 H2 控制台: http://localhost:8080/h2-console

- JDBC URL: `jdbc:h2:mem:pkl`
- User: `sa`
- Password: (空)

## License

MIT
