const Footer = () => {
  return (
    <footer className="bg-white/5 backdrop-blur-md mt-12">
      <div className="container mx-auto px-4 py-6">
        <div className="text-center text-white/70 text-sm">
          <p>© 2025 WorkerHub - 打工人工具箱</p>
          <p className="mt-2">
            让职场生活多点乐趣 😄
          </p>
          <p className="mt-2">
            <a
              href="https://beian.miit.gov.cn/"
              target="_blank"
              rel="noopener noreferrer"
              className="hover:text-white/90 transition-colors"
            >
              鲁ICP备2021046543号-1
            </a>
          </p>
        </div>
      </div>
    </footer>
  );
};

export default Footer;
