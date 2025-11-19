# WorkerHub - 打工人工具箱 💼

一个面向打工人的趣味 AI 应用聚合器，用幽默的方式解读职场生活。

## 项目简介

WorkerHub 提供 15 个沙雕 AI 应用，帮助打工人在疲惫的工作中找到快乐：

### 职场生存系列
1. **老板语翻译器** 💼 - 将老板的官方话术翻译成真实意思
2. **同事潜台词解码器** 🕵️ - 解读同事在工作消息中的隐藏含义
3. **老板语气模仿器** 👔 - 将普通语句转换成领导风格
4. **今日摸鱼理由生成器** 🐟 - 一键生成合理的摸鱼借口
5. **甩锅路由器** 🎯 - 生成完美的甩锅链条和话术模板（NEW!）
6. **工资条幻觉生成器** 💰 - 让你的工资条看起来很多（NEW!）
7. **离职信文学大赛** 📝 - 用不同文学风格生成离职信（NEW!）

### 情感解读系列
8. **舔狗日记生成器** 📖 - 根据对方的动态生成舔狗风格的内心独白
9. **直男语气翻译器** 🤷‍♂️ - 将直男的简短回复翻译成真实含义
10. **女友语录解析机** 💝 - 解析女友的反话，判断危险程度
11. **舔狗语气润色器** ✨ - 将普通消息润色成舔狗风格

### 技术娱乐系列
12. **Bug 原因推测机** 🐛 - 用沙雕风格推测 Bug 的真实原因
13. **AI 占卜机** 🔮 - 用技术圈的梗做玄学分析

### 脑洞创意系列
14. **骗自己开心生成器** 💊 - 输入负能量，自动生成自我安慰的沙雕鸡汤
15. **沙雕创业点子生成器** 💡 - 随机组合奇葩创业点子

## 功能演示

### 职场生存系列

#### 老板语翻译器
![老板语翻译器](assets/老板语翻译器.gif)

#### 同事潜台词解码器
![同事潜台词解码器](assets/同事潜台词解码器.gif)

#### 老板语气模仿器
![老板语气模仿器](assets/老板语气模仿器.gif)

#### 今日摸鱼理由生成器
![今日摸鱼理由生成器](assets/今日摸鱼理由生成器.gif)

#### 甩锅路由器
![甩锅路由器](assets/甩锅路由器.gif)

#### 工资条幻觉生成器
![工资条幻觉生成器](assets/工资条幻觉生成器.gif)

#### 离职信文学大赛
![离职信文学大赛](assets/离职信文学大赛.gif)

### 情感解读系列

#### 舔狗日记生成器
![舔狗日记生成器](assets/舔狗日记生成器.gif)

#### 直男语气翻译器
![直男语气翻译器](assets/直男语气翻译器.gif)

#### 女友语录解析机
![女友语录解析机](assets/女友语录解析机.gif)

#### 舔狗语气润色器
![舔狗语气润色器](assets/舔狗语气润色器.gif)

### 技术娱乐系列

#### Bug 原因推测机
![Bug 原因推测机](assets/Bug%20原因推测机.gif)

#### AI 占卜机
![AI 占卜机](assets/AI%20占卜机.gif)

### 脑洞创意系列

#### 骗自己开心生成器
![骗自己开心生成器](assets/骗自己开心生成器.gif)

#### 沙雕创业点子生成器
![沙雕创业点子生成器](assets/沙雕创业点子生成器.gif)

## 技术栈

### 后端
- Spring Boot 3.2.0
- Java 17
- LangChain4j (AI 集成)
- 通义千问 (Qwen)
- Caffeine (内存缓存)
- Bucket4j (令牌桶限流)
- Maven

### 前端
- React 18
- TypeScript
- Vite
- TailwindCSS
- React Router
- Zustand
- Axios
- Server-Sent Events (SSE)

## 快速开始

### 1. 环境要求

- Java 17+
- Node.js 18+
- Maven 3.6+

**注意**：本项目不再需要 Redis，使用 Caffeine 内存缓存。

### 2. 配置后端

```bash
cd workerhub-backend

# 复制环境变量配置
cp .env.example .env

# 编辑 .env，填入通义千问 API Key
```

编辑 `.env` 文件：

```properties
AI_PROVIDER=qwen
QWEN_API_KEY=your-qwen-api-key-here
QWEN_MODEL=qwen-plus
```

**获取通义千问 API Key：**

1. 访问 [阿里云百炼](https://bailian.console.aliyun.com/)
2. 开通服务（首次开通有免费额度）
3. 创建 API Key
4. 填入 `.env` 文件

### 3. 启动后端

```bash
cd workhub-backend
mvn clean install
mvn spring-boot:run
```

后端将在 `http://localhost:8080` 启动

API 文档：http://localhost:8080/swagger-ui.html

### 4. 启动前端

```bash
cd workerhub-frontend

# 安装依赖
npm install
# 或使用 pnpm
pnpm install

# 启动开发服务器
npm run dev
```

前端将在 `http://localhost:5173` 启动

## 功能特性

### 🚀 实时流式输出
- 使用 Server-Sent Events (SSE) 实现
- 打字机效果，实时显示 AI 生成内容
- 支持取消请求

### 🛡️ 多层限流保护
- IP 级别：20 次/分钟
- 全局级别：100 次/秒
- 基于 Bucket4j 令牌桶算法
- 防止恶意攻击和成本失控

### 💾 智能缓存
- 相同输入直接返回缓存结果
- Caffeine 内存缓存，1 小时有效期
- 最多缓存 1000 个条目
- 降低 API 调用成本

### 🎨 精美 UI
- 渐变色背景
- 卡片式布局
- 响应式设计
- 平滑动画效果

### 🤖 通义千问大模型
- 使用阿里云通义千问（Qwen）
- 支持 qwen-turbo、qwen-plus、qwen-max
- 首次开通有免费额度
- 国内访问稳定

## 项目结构

```
workerhub/
├── backend/                 # 后端 (Spring Boot)
│   ├── src/
│   │   └── main/java/com/workerhub/app/
│   │       ├── controller/  # 控制器
│   │       ├── service/     # 业务服务
│   │       ├── config/      # 配置类
│   │       ├── aspect/      # AOP 切面
│   │       ├── dto/         # 数据传输对象
│   │       └── exception/   # 异常处理
│   └── pom.xml
├── frontend/                # 前端 (React)
│   ├── src/
│   │   ├── components/      # 组件
│   │   ├── pages/           # 页面
│   │   ├── services/        # API & SSE 服务
│   │   ├── stores/          # 状态管理
│   │   └── types/           # 类型定义
│   └── package.json
├── docker-compose.yml       # Docker 配置
├── 技术方案.md              # 详细技术方案
├── 产品方案.md              # 详细产品方案
└── README.md                # 本文件
```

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

### 流式生成 (SSE)
```http
GET /api/v1/generate/stream?appType=boss-translator&input=这个方案再优化一下&mode=毒舌模式
```

## 配置说明

### 后端配置 (application.yml)

```yaml
# AI 提供商
ai:
  provider: openai  # openai 或 ollama

# 限流配置
rate-limit:
  enabled: true
  ip:
    capacity: 20
    refill-period: 60s

# 缓存配置
cache:
  enabled: true
  ai-response-ttl: 3600  # 1 小时
```

### 前端配置 (.env)

```env
VITE_API_BASE_URL=http://localhost:8080/api/v1
```

## 通义千问模型选择

可以在 `.env` 中配置不同的模型：

```properties
# 快速响应，成本低
QWEN_MODEL=qwen-turbo

# 平衡性能和成本（推荐）
QWEN_MODEL=qwen-plus

# 最强性能
QWEN_MODEL=qwen-max
```

## 开发指南

### 添加新应用

1. **后端**：在 `PromptTemplateService.java` 中添加 Prompt 模板：

```java
templates.put("your-app-id", """
    你是「你的应用名」，擅长...

    用户输入："{input}"
    模式：{mode}

    请输出...
    """);
```

2. **前端**：在 `src/types/index.ts` 中添加配置：

```typescript
'your-app-id': {
  id: 'your-app-id',
  name: '你的应用名',
  description: '应用描述',
  icon: '🎨',
  modes: ['模式1', '模式2'],
}
```

3. **完成！** 应用会自动显示在首页。

## 部署

### 生产环境部署

```bash
# 后端打包
cd workerhub-backend
mvn clean package
java -jar target/workerhub-backend-1.0.0.jar

# 前端打包
cd workerhub-frontend
npm run build
# 将 dist/ 目录部署到 Nginx 或其他静态服务器
```

**注意**：本项目使用 Caffeine 内存缓存，不需要 Redis，部署更简单。

## 性能优化

- ✅ 流式输出，减少等待时间
- ✅ Caffeine 内存缓存，降低重复调用
- ✅ 多层限流，防止滥用
- ✅ 异步处理，提升并发能力
- ✅ 前端代码分割，加快加载速度
- ✅ 无外部依赖，启动更快

## 未来计划

- [ ] 用户系统（历史记录、收藏）
- [ ] 更多 AI 模型支持
- [ ] 自定义 Prompt 功能
- [ ] 社区投稿和分享
- [ ] 移动端 App

## 贡献

欢迎提交 Issue 和 Pull Request！

## License

MIT License

---

Made with ❤️ by 打工人 for 打工人
