import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { getAppById } from '../types';
import StreamOutput from '../components/common/StreamOutput';
import SSEService from '../services/sse';
import { useAppStore } from '../stores/appStore';

const AppPage = () => {
  const { appId } = useParams<{ appId: string }>();
  const navigate = useNavigate();
  const app = appId ? getAppById(appId) : undefined;

  const { isGenerating, setGenerating } = useAppStore();
  const [input, setInput] = useState('');
  const [mode, setMode] = useState('');
  const [output, setOutput] = useState('');
  const [error, setError] = useState('');

  useEffect(() => {
    if (!app) {
      navigate('/');
    }
  }, [app, navigate]);

  if (!app) {
    return null;
  }

  const handleGenerate = () => {
    // 如果需要输入且输入为空，显示错误
    if (app.inputRequired !== false && !input.trim()) {
      setError('请输入内容');
      return;
    }

    setError('');
    setOutput('');
    setGenerating(true);

    // 使用 SSE 流式生成
    const cancelFn = SSEService.streamGenerate(
      app.id,
      input.trim() || '生成',
      mode || undefined,
      {
        onMessage: (chunk) => {
          setOutput((prev) => prev + chunk);
        },
        onComplete: () => {
          setGenerating(false);
        },
        onError: (err) => {
          setError(err.message || '生成失败，请重试');
          setGenerating(false);
        },
      }
    );

    // 组件卸载时取消请求
    return () => {
      cancelFn();
    };
  };

  return (
    <div className="container mx-auto px-4 py-8">
      {/* Header */}
      <div className="mb-8">
        <button
          onClick={() => navigate('/')}
          className="text-white/80 hover:text-white mb-4 flex items-center space-x-2"
        >
          <span>←</span>
          <span>返回首页</span>
        </button>

        <div className="flex items-center space-x-4">
          <span className="text-6xl">{app.icon}</span>
          <div>
            <h1 className="text-4xl font-bold text-white">{app.name}</h1>
            <p className="text-white/70 mt-1">{app.description}</p>
          </div>
        </div>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-2 gap-8">
        {/* Input Section */}
        <div className="bg-white rounded-lg shadow-xl p-6">
          <h3 className="text-lg font-semibold text-gray-800 mb-4">输入内容</h3>

          <textarea
            value={input}
            onChange={(e) => setInput(e.target.value)}
            placeholder={app.inputPlaceholder || `输入你想${app.name}的内容...`}
            className="w-full h-48 p-4 border border-gray-300 rounded-lg resize-none focus:ring-2 focus:ring-primary-500 focus:border-transparent"
            disabled={isGenerating}
          />

          {/* Mode Selection */}
          {app.modes && app.modes.length > 0 && (
            <div className="mt-4">
              <label className="block text-sm font-medium text-gray-700 mb-2">
                选择模式
              </label>
              <div className="flex flex-wrap gap-2">
                {app.modes.map((m) => (
                  <button
                    key={m}
                    onClick={() => setMode(m)}
                    className={`px-4 py-2 rounded-lg transition-colors ${
                      mode === m
                        ? 'bg-primary-500 text-white'
                        : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
                    }`}
                    disabled={isGenerating}
                  >
                    {m}
                  </button>
                ))}
              </div>
            </div>
          )}

          {/* Slider for lick-dog apps */}
          {(app.id === 'lick-dog-diary' || app.id === 'lick-dog-polisher') && (
            <div className="mt-4">
              <label className="block text-sm font-medium text-gray-700 mb-2">
                舔度：{mode || '50'}%
              </label>
              <input
                type="range"
                min="0"
                max="100"
                value={mode || '50'}
                onChange={(e) => setMode(e.target.value)}
                className="w-full"
                disabled={isGenerating}
              />
              <div className="flex justify-between text-xs text-gray-500 mt-1">
                <span>克制</span>
                <span>标准</span>
                <span>终极</span>
              </div>
            </div>
          )}

          {/* Error Message */}
          {error && (
            <div className="mt-4 p-3 bg-red-100 border border-red-300 rounded-lg text-red-700 text-sm">
              {error}
            </div>
          )}

          {/* Generate Button */}
          <button
            onClick={handleGenerate}
            disabled={isGenerating}
            className={`mt-4 w-full py-3 rounded-lg font-semibold transition-colors ${
              isGenerating
                ? 'bg-gray-400 cursor-not-allowed'
                : 'bg-primary-500 hover:bg-primary-600 text-white'
            }`}
          >
            {isGenerating ? '生成中...' : '开始生成'}
          </button>
        </div>

        {/* Output Section */}
        <div>
          <StreamOutput content={output} isStreaming={isGenerating} />
        </div>
      </div>
    </div>
  );
};

export default AppPage;
