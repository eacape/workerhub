# WorkerHub Backend

打工人沙雕应用聚合器后端服务

## 技术栈

- Spring Boot 3.2.0
- Java 17
- LangChain4j (AI 集成)
- Caffeine (内存缓存)
- Bucket4j (限流)
- Maven

## 快速开始

### 1. 环境要求

- Java 17+
- Maven 3.6+

### 2. 配置

复制 `.env.example` 到 `.env`，并填入配置：

```bash
cp .env.example .env
```

主要配置项：

```properties
# 通义千问配置
AI_PROVIDER=qwen
QWEN_API_KEY=your-api-key-here
QWEN_MODEL=qwen-plus
```

### 3. 获取通义千问 API Key

1. 访问 [阿里云百炼](https://bailian.console.aliyun.com/)
2. 开通服务并创建 API Key
3. 将 API Key 填入 `.env` 文件

### 4. 运行项目

```bash
# 安装依赖
mvn clean install

# 运行
mvn spring-boot:run
```

服务将在 `http://localhost:8080` 启动

### 5. API 文档

访问 Swagger UI：http://localhost:8080/swagger-ui.html

## API 接口

### 获取所有应用

```http
GET /api/v1/apps
```

### 同步生成

```http
POST /api/v1/generate
Content-Type: application/json

{
  "appType": "boss-translator",
  "input": "这个方案再优化一下",
  "mode": "毒舌模式"
}
```

### 流式生成（SSE）

```http
GET /api/v1/generate/stream?appType=boss-translator&input=这个方案再优化一下&mode=毒舌模式
```

## 支持的应用类型

- `boss-translator`: 老板语翻译器
- `colleague-decoder`: 同事潜台词解码器
- `lick-dog-diary`: 舔狗日记生成器
- `bug-analyzer`: Bug 原因推测机
- `self-comfort`: 骗自己开心生成器
- `boss-tone`: 老板语气模仿器
- `straight-man`: 直男语气翻译器
- `girlfriend-decoder`: 女友语录解析机
- `lick-dog-polisher`: 舔狗语气润色器
- `fish-excuse`: 今日摸鱼理由生成器
- `ai-fortune`: AI 占卜机
- `startup-idea`: 沙雕创业点子生成器

## 限流配置

- IP 级别：20 次/分钟
- 全局：100 次/秒

## 缓存策略

- Caffeine 内存缓存
- AI 响应缓存时长：1 小时
- 最多缓存 1000 个条目
- 相同输入会直接返回缓存结果

## 通义千问模型说明

本项目使用阿里云通义千问大模型，支持以下模型：

- `qwen-turbo`: 快速响应，适合简单任务
- `qwen-plus`: 平衡性能和成本（推荐）
- `qwen-max`: 最强性能

可以在 `.env` 中通过 `QWEN_MODEL` 配置。

## 项目结构

```
backend/
├── src/main/java/com/workerhub/app/
│   ├── aspect/          # AOP 切面（限流）
│   ├── config/          # 配置类
│   ├── controller/      # 控制器
│   ├── dto/             # 数据传输对象
│   ├── exception/       # 异常类
│   └── service/         # 业务服务
└── src/main/resources/
    └── application.yml  # 配置文件
```

## License

MIT
