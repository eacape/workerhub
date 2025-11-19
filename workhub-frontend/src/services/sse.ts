const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api/v1';

export interface SSECallbacks {
  onMessage: (chunk: string) => void;
  onComplete: () => void;
  onError: (error: Error) => void;
}

/**
 * SSE 流式生成服务
 */
export class SSEService {
  /**
   * 流式生成内容
   *
   * @param appType 应用类型
   * @param input 用户输入
   * @param mode 模式（可选）
   * @param callbacks 回调函数
   * @returns 取消函数
   */
  static streamGenerate(
    appType: string,
    input: string,
    mode: string | undefined,
    callbacks: SSECallbacks
  ): () => void {
    const { onMessage, onComplete, onError } = callbacks;

    // 构建 URL
    const params = new URLSearchParams();
    params.set('appType', appType);
    params.set('input', input);
    if (mode) {
      params.set('mode', mode);
    }

    const url = `${API_BASE_URL}/generate/stream?${params.toString()}`;

    // 创建 EventSource
    const eventSource = new EventSource(url);

    // 监听消息事件
    eventSource.addEventListener('message', (event) => {
      const data = event.data;
      if (data && data !== '[DONE]') {
        onMessage(data);
      }
    });

    // 监听完成事件
    eventSource.addEventListener('complete', () => {
      eventSource.close();
      onComplete();
    });

    // 监听错误事件
    eventSource.onerror = (error) => {
      console.error('SSE Error:', error);
      eventSource.close();
      onError(new Error('流式传输错误'));
    };

    // 返回取消函数
    return () => {
      eventSource.close();
    };
  }
}

export default SSEService;
