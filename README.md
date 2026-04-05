# 书签管理系统

一个现代化的书签管理系统，支持书签的添加、编辑、分类、搜索和分享等功能。

## 项目结构

```
book_mark/
├── frontend/           # 前端项目
│   ├── public/         # 静态资源
│   ├── src/            # 源代码
│   │   ├── assets/     # 资源文件
│   │   ├── components/ # 组件
│   │   ├── router/     # 路由
│   │   ├── stores/     # 状态管理
│   │   ├── utils/      # 工具函数
│   │   ├── views/      # 页面
│   │   ├── App.vue     # 根组件
│   │   ├── main.js     # 入口文件
│   │   └── style.css   # 全局样式
│   ├── index.html      # HTML模板
│   ├── package.json    # 项目配置
│   └── vite.config.js  # Vite配置
├── backend/            # 后端项目
├── .gitignore          # Git忽略文件
└── README.md           # 项目说明
```

## 技术栈

- **前端**: Vue 3, Vite, JavaScript, CSS
- **后端**: Java, Spring Boot
- **数据库**: MySQL

## 功能特性

- ✅ 书签管理（添加、编辑、删除、查看）
- ✅ 书签分类
- ✅ 书签搜索
- ✅ 书签布局切换（卡片、列表、紧凑）
- ✅ 回收站功能
- ✅ 用户认证（登录、注册）
- ✅ 用户个人资料管理

## 安装与运行

### 前端

1. 进入前端目录
   ```bash
   cd frontend
   ```

2. 安装依赖
   ```bash
   npm install
   ```

3. 运行开发服务器
   ```bash
   npm run dev
   ```

4. 构建生产版本
   ```bash
   npm run build
   ```

### 后端

1. 进入后端目录
   ```bash
   cd backend
   ```

2. 构建项目
   ```bash
   mvn clean package
   ```

3. 运行应用
   ```bash
   java -jar target/bookmark-backend-1.0-SNAPSHOT.jar
   ```

## 环境要求

- Node.js 14.0+
- npm 6.0+
- Java 11+
- Maven 3.0+
- MySQL 8.0+

## 贡献

欢迎提交Issue和Pull Request！

## 许可证

MIT License
