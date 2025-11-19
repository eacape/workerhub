# WorkerHub Frontend

打工人沙雕应用聚合器前端

## 技术栈

- React 18
- TypeScript
- Vite
- TailwindCSS
- React Router
- Zustand (状态管理)
- Axios (HTTP 客户端)
- EventSource (SSE)

## 快速开始

### 1. 安装依赖

```bash
npm install
# 或使用 pnpm
pnpm install
```

### 2. 配置环境变量

复制 `.env.example` 到 `.env`：

```bash
cp .env.example .env
```

修改 API 地址（如果需要）：

```env
VITE_API_BASE_URL=http://localhost:8080/api/v1
```

### 3. 运行开发服务器

```bash
npm run dev
# 或使用 pnpm
pnpm dev
```

访问：http://localhost:5173

### 4. 构建生产版本

```bash
npm run build
```

构建产物在 `dist/` 目录。

## 项目结构

```
frontend/
├── src/
│   ├── components/        # 组件
│   │   ├── common/        # 通用组件
│   │   └── apps/          # 应用专属组件
│   ├── pages/             # 页面
│   │   ├── Home.tsx       # 首页（应用列表）
│   │   └── AppPage.tsx    # 应用详情页
│   ├── services/          # 服务
│   │   ├── api.ts         # API 服务
│   │   └── sse.ts         # SSE 服务
│   ├── stores/            # 状态管理
│   │   └── appStore.ts    # 应用状态
│   ├── types/             # 类型定义
│   │   └── index.ts       # 类型和配置
│   ├── App.tsx            # 根组件
│   └── main.tsx           # 入口文件
├── public/                # 静态资源
└── index.html             # HTML 模板
```

## 功能特性

### 1. 应用列表
- 展示 12 个沙雕应用
- 卡片式布局，hover 动画
- 响应式设计

### 2. 应用详情页
- 左右分栏布局
- 输入区域：支持文本输入、模式选择、滑条控制
- 输出区域：流式显示 AI 生成内容
- 实时打字机效果

### 3. SSE 流式输出
- 使用 EventSource API
- 实时接收 AI 生成内容
- 支持取消请求
- 错误处理

### 4. 用户体验
- 加载动画
- 错误提示
- 一键复制结果
- 响应式设计（支持手机、平板、桌面）

## 应用列表

1. 老板语翻译器
2. 同事潜台词解码器
3. 舔狗日记生成器
4. Bug 原因推测机
5. 骗自己开心生成器
6. 老板语气模仿器
7. 直男语气翻译器
8. 女友语录解析机
9. 舔狗语气润色器
10. 今日摸鱼理由生成器
11. AI 占卜机
12. 沙雕创业点子生成器

## 开发指南

### 添加新应用

1. 在 `src/types/index.ts` 的 `APP_CONFIGS` 中添加配置：

```typescript
'your-app-id': {
  id: 'your-app-id',
  name: '你的应用名',
  description: '应用描述',
  icon: '🎨',
  modes: ['模式1', '模式2'], // 可选
}
```

2. 后端添加对应的 Prompt 模板

3. 完成！应用会自动显示在首页

### 自定义样式

- 主要颜色配置在 `tailwind.config.js`
- 全局样式在 `src/index.css`

## License

MIT
