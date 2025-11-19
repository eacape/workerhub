import axios from 'axios';
import type { ApiResponse, GenerateRequest } from '../types';

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api/v1';

/**
 * API 客户端实例
 */
export const apiClient = axios.create({
  baseURL: API_BASE_URL,
  timeout: 60000,
  headers: {
    'Content-Type': 'application/json',
  },
});

/**
 * 请求拦截器
 */
apiClient.interceptors.request.use(
  (config) => {
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

/**
 * 响应拦截器
 */
apiClient.interceptors.response.use(
  (response) => {
    return response;
  },
  (error) => {
    if (error.response) {
      // 服务器返回错误
      console.error('API Error:', error.response.data);
      return Promise.reject(error.response.data);
    } else if (error.request) {
      // 请求发送失败
      console.error('Network Error:', error.message);
      return Promise.reject({ message: '网络错误，请检查连接' });
    } else {
      // 其他错误
      console.error('Error:', error.message);
      return Promise.reject({ message: error.message });
    }
  }
);

/**
 * API 服务
 */
export const apiService = {
  /**
   * 获取所有应用类型
   */
  async getApps(): Promise<Record<string, string>> {
    const response = await apiClient.get<ApiResponse<Record<string, string>>>('/apps');
    return response.data.data;
  },

  /**
   * 同步生成（非流式）
   */
  async generate(request: GenerateRequest): Promise<string> {
    const response = await apiClient.post<ApiResponse<string>>('/generate', request);
    return response.data.data;
  },

  /**
   * 健康检查
   */
  async healthCheck(): Promise<string> {
    const response = await apiClient.get<ApiResponse<string>>('/health');
    return response.data.data;
  },
};

export default apiService;
