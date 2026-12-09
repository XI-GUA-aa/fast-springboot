# Fast 全栈项目

本仓库包含 Spring Boot 后端和 Vue 前端，两个项目分别放在同级目录。

```text
fast/
├── springboot/    Spring Boot 后端
└── vue/           Vue 前端
```

## 启动后端

先阅读 [后端启动说明](springboot/README.md)，在 IntelliJ IDEA 的运行配置中设置 `springboot/.env.example` 中的环境变量，然后启动 `SpringbootApplication`。

## 启动前端

在终端执行：

```powershell
cd vue
npm install
npm run dev
```

前端依赖目录 `node_modules` 和构建目录 `dist` 不需要提交。
