import path from 'node:path'
import { fileURLToPath } from 'node:url'
import { defineConfig, loadEnv } from 'vite'
import createVitePlugins from './vite/plugins'

// ES 模块中没有内置的 __dirname，这里手动计算项目目录。
const __dirname = path.dirname(fileURLToPath(import.meta.url))

export default defineConfig(({ mode, command }) => {
  // 根据当前模式读取对应的 .env 文件。
  const env = loadEnv(mode, process.cwd())
  const isBuild = command === 'build'

  return {
    // 构建后使用相对路径加载静态资源。
    base: './',

    // 加载 Vue 等 Vite 插件。
    plugins: createVitePlugins(env, isBuild),

    // 路径别名和自动解析的文件扩展名。
    resolve: {
      alias: {
        // ~ 指向项目根目录。
        '~': path.resolve(__dirname, './'),
        // @ 指向 src 目录。
        '@': path.resolve(__dirname, './src'),
      },
      extensions: [
        '.mjs',
        '.js',
        '.ts',
        '.jsx',
        '.tsx',
        '.json',
        '.vue',
      ],
    },

    // 本地开发服务器配置。
    server: {
      // 允许通过本机 IP 地址访问。
      host: true,
      port: 90,
      open: true,

      // 将 /base 开头的请求代理到 Spring Boot。
      proxy: {
        '/base': {
          target: 'http://localhost:8080',
          changeOrigin: true,
          // 去掉请求路径开头的 /base，例如 /base/login 转为 /login。
          rewrite: (url) => url.replace(/^\/base/, ''),
        },
      },
    },
  }
})
