import { UserConfigFn } from 'vite';
import { overrideVaadinConfig } from './vite.generated';

const customConfig: UserConfigFn = (env) => ({
    // Here you can add custom Vite parameters
    // https://vitejs.dev/config/
    // 禁用 CSS 代码分割，加快开发速度
    build: {
        cssCodeSplit: false,
        // 开发模式下禁用压缩
        minify: env.mode === 'production',
    },
    // 优化依赖预构建
    optimizeDeps: {
        // 强制预构建特定依赖
        include: ['react', 'react-dom', 'antd', '@ant-design/icons'],
        // 排除不需要预构建的依赖
        // exclude: [],
    },
    // 启用缓存
    cacheDir: './node_modules/.vite',
});

export default overrideVaadinConfig(customConfig);
