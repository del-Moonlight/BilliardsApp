# 球友圈 · BilliardsApp

基于 **Spring Boot + WebSocket** 的全栈台球社交与场馆服务平台，涵盖用户登录注册、附近场馆检索、约战广场匹配、实时私信及管理员内容管控等功能。

> 部署说明：项目曾打包为 JAR 并通过 `nohup` 部署至腾讯云轻量应用服务器（Ubuntu）完成公网访问验证，测试实例目前已到期释放。当前仓库默认采用 **H2 嵌入式数据库**，支持本地开箱即用。

## 技术栈
- **后端**：JDK 17+、Spring Boot [打开 pom.xml 填写版本号]、Spring Data JPA、WebSocket
- **数据库**：H2 嵌入式数据库（本地文件模式，免额外安装配置 MySQL）
- **前端**：HTML / CSS / JavaScript（内置单页 `src/main/resources/static/index.html`）
- **构建与部署**：Maven（含 `mvnw`）、IntelliJ IDEA、腾讯云轻量应用服务器（Ubuntu + `nohup` 运行 JAR）

## 核心功能模块
- **用户体系**：支持注册登录，自动分配 `#ID` 与主题色头像，通过浏览器 `LocalStorage` 持久化登录状态
- **附近场馆**：卡片化展示场馆地址、评分、球桌数量与价格，支持关键词检索
- **约战广场**：支持发布、撤回、申请约战及按地点/技术要求检索
- **实时私信**：基于 WebSocket（`ChatEndpoint` / `WebSocketConfig`）实现双向实时通信与在线/离线状态展示
- **权限管控**：区分普通用户与管理员（Admin），支持管理员强制撤回不合规约战信息

## 项目目录结构
```text
src/main/java/com/billiards/app/
├── controller/
│   ├── AuthController.java        # 用户注册/登录认证接口
│   └── MatchController.java       # 约战发布/检索/管理接口
├── dto/
│   └── ApiResponse.java           # 统一响应数据结构封装
├── entity/
│   ├── MatchInfo.java             # 约战信息实体
│   └── User.java                  # 用户实体
├── repository/
│   ├── MatchRepository.java       # 约战 Spring Data JPA 数据访问接口
│   └── UserRepository.java        # 用户 Spring Data JPA 数据访问接口
├── websocket/
│   ├── ChatEndpoint.java          # WebSocket 实时聊天端点
│   └── WebSocketConfig.java       # WebSocket 配置类
└── BilliardsApplication.java      # Spring Boot 启动类
src/main/resources/
├── application.properties         # 应用与 H2 数据库配置
├── static/index.html              # 前端页面与交互逻辑
└── templates/
