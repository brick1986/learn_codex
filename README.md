# Game RESTful Web Server (Java)

一个使用 **Spring Boot** 实现的 RESTful 风格游戏服务端，提供游戏资源的增删改查。

## 技术栈
- Java 17
- Spring Boot 3
- Spring Web
- Bean Validation
- JUnit + MockMvc

## API 设计
基础路径：`/api/games`

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | `/api/games` | 查询所有游戏 |
| GET | `/api/games/{id}` | 按 ID 查询游戏 |
| POST | `/api/games` | 创建游戏 |
| PUT | `/api/games/{id}` | 更新游戏 |
| DELETE | `/api/games/{id}` | 删除游戏 |

### 示例请求（创建游戏）
```bash
curl -X POST http://localhost:8080/api/games \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Arena Clash",
    "genre": "MOBA",
    "maxPlayers": 10,
    "platform": "PC"
  }'
```

## 运行
```bash
mvn spring-boot:run
```

## 测试
```bash
mvn test
```
