import { useEffect, useRef, useState } from 'react';

interface StreamOutputProps {
  content: string;
  isStreaming: boolean;
}

const StreamOutput = ({ content, isStreaming }: StreamOutputProps) => {
  const outputRef = useRef<HTMLDivElement>(null);
  const [copyStatus, setCopyStatus] = useState<'idle' | 'success' | 'error'>('idle');

  // 自动滚动到底部
  useEffect(() => {
    if (outputRef.current) {
      outputRef.current.scrollTop = outputRef.current.scrollHeight;
    }
  }, [content]);

  // 处理复制到剪贴板
  const handleCopy = async () => {
    try {
      await navigator.clipboard.writeText(content);
      setCopyStatus('success');
      setTimeout(() => setCopyStatus('idle'), 2000);
    } catch (err) {
      console.error('复制失败:', err);
      setCopyStatus('error');
      setTimeout(() => setCopyStatus('idle'), 2000);
    }
  };

  return (
    <div className="bg-white rounded-lg shadow-xl p-6">
      <div className="flex items-center justify-between mb-4">
        <h3 className="text-lg font-semibold text-gray-800">
          {isStreaming ? '生成中...' : '生成结果'}
        </h3>
        {isStreaming && (
          <div className="flex space-x-1">
            <span className="w-2 h-2 bg-primary-500 rounded-full animate-bounce"></span>
            <span className="w-2 h-2 bg-primary-500 rounded-full animate-bounce delay-100"></span>
            <span className="w-2 h-2 bg-primary-500 rounded-full animate-bounce delay-200"></span>
          </div>
        )}
      </div>

      <div
        ref={outputRef}
        className="min-h-[200px] max-h-[400px] overflow-y-auto bg-gray-50 rounded-lg p-4"
      >
        {content ? (
          <div className="whitespace-pre-wrap text-gray-800 leading-relaxed">
            {content}
            {isStreaming && (
              <span className="inline-block w-2 h-5 bg-primary-500 animate-pulse ml-1"></span>
            )}
          </div>
        ) : (
          <div className="text-gray-400 text-center py-8">
            输入内容后点击生成按钮
          </div>
        )}
      </div>

      {!isStreaming && content && (
        <div className="mt-4 flex space-x-2">
          <button
            onClick={handleCopy}
            className={`px-4 py-2 text-white rounded-lg transition-colors ${
              copyStatus === 'success'
                ? 'bg-green-500 hover:bg-green-600'
                : copyStatus === 'error'
                ? 'bg-red-500 hover:bg-red-600'
                : 'bg-primary-500 hover:bg-primary-600'
            }`}
          >
            {copyStatus === 'success'
              ? '✓ 已复制'
              : copyStatus === 'error'
              ? '✗ 复制失败'
              : '复制结果'}
          </button>
        </div>
      )}
    </div>
  );
};

export default StreamOutput;
