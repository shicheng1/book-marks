# 个人书签管理系统

一个功能全面的个人书签管理网站，支持书签的添加、分类、搜索、编辑、备份、分享等功能。

## 技术栈

### 前端
- Vue 3 + Composition API
- Vite 构建工具
- Element Plus UI组件库
- Pinia 状态管理
- Vue Router 路由管理
- Axios HTTP请求

### 后端
- Spring Boot 3.2.0
- Spring Security + JWT 安全认证
- MyBatis-Plus ORM框架
- MySQL 数据库
- Lombok 代码简化
- Hutool 工具库
- OkHttp HTTP客户端
- Knife4j 接口文档

## 功能特性

### 基础功能
- ✅ 添加书签（手动添加 + 自动抓取）
- ✅ 书签展示（卡片/列表双布局）
- ✅ 分类管理（自定义分类文件夹）
- ✅ 搜索功能（实时/模糊搜索）
- ✅ 编辑/删除书签
- ✅ 数据导出/导入

### 进阶功能
- ✅ 标签系统（多标签组合筛选）
- ✅ 收藏/置顶功能
- ✅ 访问统计（点击次数、最后访问时间）
- ✅ 暗黑模式/主题切换
- ✅ 响应式适配
- ✅ 重复链接检测

### 高级功能
- ✅ 用户系统（注册、登录、信息管理）
- ✅ 公开/私有书签设置
- ✅ 书签分享（生成分享链接和二维码）
- ✅ 断链检测（自动检查链接有效性）
- ✅ 阅读进度/稍后读功能
- ✅ 云端同步

### 体验优化
- ✅ 网址自动补全
- ✅ 一键复制书签链接
- ✅ 拖拽排序
- ✅ 快捷键操作
- ✅ 快捷筛选（最近添加、最常访问）
- ✅ 回收站（7天自动清理）

## 项目结构

```
book_mark/
├── frontend/                     # 前端源码
│   ├── src/
│   │   ├── views/                    # 页面组件
│   │   │   ├── Home.vue             # 首页
│   │   │   ├── Login.vue            # 登录页
│   │   │   ├── Register.vue         # 注册页
│   │   │   ├── UserProfile.vue      # 个人资料
│   │   │   ├── BookmarkList.vue     # 书签列表
│   │   │   ├── AddBookmark.vue      # 添加书签
│   │   │   ├── EditBookmark.vue     # 编辑书签
│   │   │   └── RecycleBin.vue       # 回收站
│   │   ├── router/                   # 路由配置
│   │   ├── stores/                   # 状态管理
│   │   ├── components/               # 组件
│   │   ├── assets/                   # 静态资源
│   │   ├── App.vue                   # 根组件
│   │   ├── main.js                   # 入口文件
│   │   └── style.css                 # 全局样式
│   ├── public/                     # 公共资源
│   ├── index.html                  # HTML模板
│   ├── package.json                # 项目配置
│   ├── vite.config.js              # Vite配置
│   └── package-lock.json           # 依赖锁定
├── backend/                      # 后端源码
│   └── src/main/java/com/bookmark/
│       ├── controller/           # 控制器层
│       ├── service/              # 服务层
│       ├── repository/           # 数据访问层
│       ├── entity/               # 实体类
│       ├── config/               # 配置类
│       ├── util/                 # 工具类
│       └── BookmarkApplication.java # 启动类
│   └── src/main/resources/
│       ├── application.yml       # 应用配置
│       └── schema.sql           # 数据库脚本
├── pom.xml                      # Maven配置
├── README.md                    # 项目文档
├── .gitignore                   # Git忽略文件
└── 个人书签管理网站需求文档（完整版）.md  # 需求文档
```

## 数据库表结构

- `user` - 用户表
- `category` - 分类表
- `tag` - 标签表
- `bookmark` - 书签表
- `bookmark_tag` - 书签标签关联表
- `access_log` - 访问统计表
- `share` - 分享表
- `recycle_bin` - 回收站表

## 快速开始

### 前端启动
```bash
# 进入前端目录
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

### 后端启动
```bash
# 进入后端目录
cd backend

# 编译运行
mvn spring-boot:run
```

### 数据库配置
```yaml
# application.yml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/bookmark?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=UTC
    username: root
    password: root
```

## API接口

### 用户接口
- POST `/api/users/register` - 用户注册
- POST `/api/users/login` - 用户登录
- GET `/api/users/{id}` - 获取用户信息
- PUT `/api/users/{id}` - 更新用户信息

### 书签接口
- POST `/api/bookmarks` - 创建书签
- GET `/api/bookmarks/user/{userId}` - 获取用户书签列表
- GET `/api/bookmarks/user/{userId}/category/{categoryId}` - 按分类获取书签
- GET `/api/bookmarks/user/{userId}/search` - 搜索书签
- PUT `/api/bookmarks/{id}` - 更新书签
- DELETE `/api/bookmarks/{id}` - 删除书签

### 分类接口
- POST `/api/categories` - 创建分类
- GET `/api/categories/user/{userId}` - 获取用户分类列表
- PUT `/api/categories/{id}` - 更新分类
- DELETE `/api/categories/{id}` - 删除分类

### 标签接口
- POST `/api/tags` - 创建标签
- GET `/api/tags/user/{userId}` - 获取用户标签列表
- PUT `/api/tags/{id}` - 更新标签
- DELETE `/api/tags/{id}` - 删除标签

### 分享接口
- POST `/api/shares` - 创建分享
- GET `/api/shares/user/{userId}` - 获取用户分享列表
- GET `/api/shares/{shareCode}` - 获取分享的书签
- DELETE `/api/shares/{id}` - 删除分享

### 断链检测接口
- GET `/api/link-check/user/{userId}` - 检查用户所有书签链接
- GET `/api/link-check/bookmark/{bookmarkId}` - 检查单个书签链接

### 回收站接口
- GET `/api/recycle-bin/user/{userId}` - 获取回收站列表
- POST `/api/recycle-bin/restore/{id}` - 恢复书签
- DELETE `/api/recycle-bin/permanent/{id}` - 永久删除
- DELETE `/api/recycle-bin/empty/{userId}` - 清空回收站

## 开发建议

1. 优先搭建前后端基础架构，完成核心接口与页面的联调
2. 重点关注用户数据安全、接口性能、多设备适配
3. 做好代码注释和规范，便于后续维护和扩展
4. 预留接口，便于后续添加新功能

## 许可证

MIT License
