/**
 * 应用类型
 */
export interface AppType {
  id: string;
  name: string;
  description: string;
  icon: string;
  modes?: string[];
  inputPlaceholder?: string;
  inputRequired?: boolean;
}

/**
 * 生成请求
 */
export interface GenerateRequest {
  appType: string;
  input: string;
  mode?: string;
}

/**
 * API 响应
 */
export interface ApiResponse<T> {
  code: number;
  message: string;
  data: T;
  timestamp: number;
}

/**
 * 应用配置
 */
export const APP_CONFIGS: Record<string, AppType> = {
  'boss-translator': {
    id: 'boss-translator',
    name: '老板语翻译器',
    description: '将老板的官方话术翻译成真实意思',
    icon: '💼',
    modes: ['毒舌模式', '真相模式', '鸡汤反转模式'],
    inputPlaceholder: '输入老板说的话，如：这个方案再优化一下',
    inputRequired: true,
  },
  'colleague-decoder': {
    id: 'colleague-decoder',
    name: '同事潜台词解码器',
    description: '解读同事在工作消息中的隐藏含义',
    icon: '🕵️',
    modes: ['礼貌模式', '真实模式', '坏笑模式'],
    inputPlaceholder: '输入同事发的消息，如：我稍后看下',
    inputRequired: true,
  },
  'lick-dog-diary': {
    id: 'lick-dog-diary',
    name: '舔狗日记生成器',
    description: '根据对方的动态生成舔狗风格的内心独白',
    icon: '📖',
    modes: [], // 使用滑条控制
    inputPlaceholder: '输入TA的朋友圈内容，如：今天天气真好',
    inputRequired: true,
  },
  'bug-analyzer': {
    id: 'bug-analyzer',
    name: 'Bug 原因推测机',
    description: '用沙雕风格推测 Bug 的真实原因',
    icon: '🐛',
    inputPlaceholder: '输入报错信息，如：NullPointerException at line 42',
    inputRequired: true,
  },
  'self-comfort': {
    id: 'self-comfort',
    name: '骗自己开心生成器',
    description: '输入负能量，自动生成自我安慰的沙雕鸡汤',
    icon: '💊',
    inputPlaceholder: '输入你的烦恼，如：今天被老板骂了',
    inputRequired: true,
  },
  'boss-tone': {
    id: 'boss-tone',
    name: '老板语气模仿器',
    description: '将普通语句转换成领导风格',
    icon: '👔',
    modes: ['严肃版', '官方腔', '暗示版'],
    inputPlaceholder: '输入你想说的话，如：这事得赶紧做',
    inputRequired: true,
  },
  'straight-man': {
    id: 'straight-man',
    name: '直男语气翻译器',
    description: '将直男的简短回复翻译成真实含义',
    icon: '🤷‍♂️',
    modes: ['恋爱初期', '分手冷战期', '社恐防御期'],
    inputPlaceholder: '输入直男说的话，如：我吃饱了',
    inputRequired: true,
  },
  'girlfriend-decoder': {
    id: 'girlfriend-decoder',
    name: '女友语录解析机',
    description: '解析女友的反话，判断危险程度',
    icon: '💝',
    inputPlaceholder: '输入女友说的话，如：没生气',
    inputRequired: true,
  },
  'lick-dog-polisher': {
    id: 'lick-dog-polisher',
    name: '舔狗语气润色器',
    description: '将普通消息润色成舔狗风格',
    icon: '✨',
    modes: [], // 使用滑条控制
    inputPlaceholder: '输入你想发的消息，如：你在吗？',
    inputRequired: true,
  },
  'fish-excuse': {
    id: 'fish-excuse',
    name: '今日摸鱼理由生成器',
    description: '一键生成合理的摸鱼借口',
    icon: '🐟',
    inputPlaceholder: '输入摸鱼的时间，如：1小时',
    inputRequired: false,
  },
  'ai-fortune': {
    id: 'ai-fortune',
    name: 'AI 占卜机',
    description: '用技术圈的梗做玄学分析',
    icon: '🔮',
    inputPlaceholder: '输入你的姓名',
    inputRequired: true,
  },
  'startup-idea': {
    id: 'startup-idea',
    name: '沙雕创业点子生成器',
    description: '随机组合奇葩创业点子',
    icon: '💡',
    inputPlaceholder: '输入创业领域，不输入也行.....',
    inputRequired: false,
  },
  'blame-router': {
    id: 'blame-router',
    name: '甩锅路由器',
    description: '生成完美的甩锅链条和话术',
    icon: '🎯',
    modes: ['经典路径', '创意路径', '终极路径'],
    inputPlaceholder: '输入出了什么问题，如：线上系统崩了',
    inputRequired: true,
  },
  'salary-illusion': {
    id: 'salary-illusion',
    name: '工资条幻觉生成器',
    description: '让你的工资条看起来很多',
    icon: '💰',
    inputPlaceholder: '输入你的真实工资，如：5000',
    inputRequired: true,
  },
  'resignation-letter': {
    id: 'resignation-letter',
    name: '离职信文学大赛',
    description: '用不同文学风格生成离职信',
    icon: '📝',
    modes: ['文艺青年版', '阴阳怪气版', '法律擦边版', '摆烂版'],
    inputPlaceholder: '输入离职原因，如：钱少事多离家远',
    inputRequired: false,
  },
};

/**
 * 获取所有应用列表
 */
export const getAllApps = (): AppType[] => {
  return Object.values(APP_CONFIGS);
};

/**
 * 根据 ID 获取应用配置
 */
export const getAppById = (id: string): AppType | undefined => {
  return APP_CONFIGS[id];
};
