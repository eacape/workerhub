import { Link } from 'react-router-dom';
import { getAllApps } from '../types';

const Home = () => {
  const apps = getAllApps();

  return (
    <div className="container mx-auto px-4 py-12">
      {/* Hero Section */}
      <div className="text-center mb-12">
        <h1 className="text-5xl font-bold text-white mb-4">
          打工人工具箱 💼
        </h1>
        <p className="text-xl text-white/80 mb-2">
          用 AI 为职场生活增添乐趣
        </p>
        <p className="text-white/60">
          15 个沙雕应用，让你在疲惫的打工生活中找到快乐
        </p>
      </div>

      {/* Apps Grid - 3 行 5 列布局 */}
      <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5 gap-6">
        {apps.map((app) => (
          <Link
            key={app.id}
            to={`/app/${app.id}`}
            className="group bg-white/10 backdrop-blur-md rounded-xl p-6 hover:bg-white/20 transition-all duration-300 hover:scale-105 hover:shadow-2xl"
          >
            <div className="text-5xl mb-4 group-hover:scale-110 transition-transform">
              {app.icon}
            </div>
            <h3 className="text-xl font-bold text-white mb-2">
              {app.name}
            </h3>
            <p className="text-white/70 text-sm">
              {app.description}
            </p>
          </Link>
        ))}
      </div>

      {/* Features */}
      <div className="mt-16 grid grid-cols-1 md:grid-cols-3 gap-8">
        <div className="text-center">
          <div className="text-4xl mb-2">⚡</div>
          <h4 className="text-white font-semibold mb-2">实时生成</h4>
          <p className="text-white/70 text-sm">
            流式输出，打字机效果，体验更流畅
          </p>
        </div>
        <div className="text-center">
          <div className="text-4xl mb-2">🎨</div>
          <h4 className="text-white font-semibold mb-2">多种模式</h4>
          <p className="text-white/70 text-sm">
            每个应用都有多种风格模式可选
          </p>
        </div>
        <div className="text-center">
          <div className="text-4xl mb-2">🚀</div>
          <h4 className="text-white font-semibold mb-2">完全免费</h4>
          <p className="text-white/70 text-sm">
            所有功能免费使用，无需登录
          </p>
        </div>
      </div>
    </div>
  );
};

export default Home;
