import { Link } from 'react-router-dom';

const Header = () => {
  return (
    <header className="bg-white/10 backdrop-blur-md shadow-lg">
      <div className="container mx-auto px-4 py-4">
        <div className="flex items-center justify-between">
          <Link to="/" className="flex items-center space-x-2">
            <span className="text-3xl">💼</span>
            <div>
              <h1 className="text-2xl font-bold text-white">WorkerHub</h1>
              <p className="text-xs text-white/80">打工人工具箱</p>
            </div>
          </Link>

          <nav className="hidden md:flex space-x-6">
            <Link
              to="/"
              className="text-white/90 hover:text-white transition-colors"
            >
              首页
            </Link>
            <a
              href="https://github.com/yourusername/workerhub"
              target="_blank"
              rel="noopener noreferrer"
              className="text-white/90 hover:text-white transition-colors"
            >
              GitHub
            </a>
          </nav>
        </div>
      </div>
    </header>
  );
};

export default Header;
