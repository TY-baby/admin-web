# My Project —— 网站推流点击追踪系统

面试演示项目，包含官网、推流管理后台、FastAPI 接口服务三部分。

## 一、目录结构

    my-project/
    ├── docker-compose.yml        # 三服务编排：MySQL + FastAPI + Nginx
    ├── Dockerfile.frontend       # 一个 Nginx 同时构建托管两个前端
    ├── nginx/default.conf        # 单域名多前端路由 + API 反向代理
    ├── deploy.sh                 # 一键部署
    ├── stop-admin-web.sh         # 下线旧的 admin-web 部署，释放 80 端口
    ├── stop-my-project.sh        # 下线 my-project 部署，释放 80/8000/3307
    ├── init-git.ps1              # Git 初始化（同仓库，独立分支 my-project）
    ├── web-pc/                   # 官网前端  Vue2 + vue-cli5
    ├── web-front/                # 推流后台  Vue2 + vue-cli5 + Element UI + Vuex
    ├── web-back/                 # 后端接口  Python + FastAPI + SQLAlchemy
    └── web-diy/                  # 新项目：DIY 在线设计编辑器（详见第十二节）

## 二、技术栈

| 层 | 技术 |
|---|---|
| 官网前端 web-pc | Vue 2.6 + Vue Router 3 + Axios + SCSS |
| 后台前端 web-front | Vue 2.6 + Element UI 2.15 + Vuex 3 + Vue Router 3 |
| 后端 web-back | Python 3.11 + FastAPI + SQLAlchemy 2.0 + PyMySQL + PyJWT |
| 数据库 | MySQL 8.0（库名 my_project） |
| 部署 | Docker Compose + Nginx 反向代理 |

## 三、单域名部署两个前端（重点）

只有一个域名 www.base-room.cn，通过 Nginx 路径分发实现共存：

| 访问地址 | 指向 | 说明 |
|---|---|---|
| www.base-room.cn/ | web-pc 构建产物 | 官网，publicPath = / |
| www.base-room.cn/admin/ | web-front 构建产物 | 后台，publicPath = /admin/，router base = /admin/ |
| www.base-room.cn/api/ | 反代 backend:8000 | FastAPI 接口 |

三个必须对齐的配置，错一个后台就会白屏或刷新 404：

1. web-front/vue.config.js  ->  publicPath: '/admin/'
2. web-front/src/router/index.js  ->  new VueRouter({ base: '/admin/' })
3. nginx/default.conf  ->  location /admin/ { try_files $uri $uri/ /admin/index.html; }

Dockerfile.frontend 中把两个构建产物分别拷到：

    /usr/share/nginx/html          <- web-pc
    /usr/share/nginx/html/admin    <- web-front

## 四、数据库设计

库名 my_project，三张表由 SQLAlchemy 首次启动自动创建。

### news —— 官网新闻/推广链接源
| 字段 | 说明 |
|---|---|
| id | 主键 |
| title | 新闻标题 |
| category | 栏目分类 |
| summary | 摘要 |
| url | 跳转目标链接 |
| fee | 该链接携带的费用字段 |
| publish_time | 发布时间 |

### click_log —— 点击流水（每点一次写一行）
| 字段 | 说明 |
|---|---|
| id | 主键 |
| news_id | 关联新闻 |
| title | 新闻标题（冗余，便于统计） |
| fee | 本次点击对应费用 |
| url | 本次点击的链接 |
| ip | 点击者真实 IP |
| click_time | 点击时间 |

点击次数不单独存字段，由 click_log 记录条数 COUNT 聚合得出。
好处：并发下不会丢计数，且完整保留每一次的时间与 IP 明细，可审计。

### users —— 后台账号
默认账号 admin，密码 123456（PBKDF2-SHA256 加盐哈希存储）。

## 五、接口清单

| 方法 | 路径 | 鉴权 | 说明 |
|---|---|---|---|
| GET | /api/health | 否 | 健康检查 |
| GET | /api/news | 否 | 官网新闻列表 |
| GET | /api/news/{id} | 否 | 新闻详情 |
| POST | /api/click | 否 | 记录点击（标题/费用/IP/时间） |
| POST | /api/auth/login | 否 | 后台登录，返回 JWT |
| GET | /api/auth/info | 是 | 当前登录用户信息 |
| GET | /api/transactions | 是 | 交易信息聚合列表（分页+搜索） |

统一响应体（与前端 request.js 拦截器约定一致）：

    { "code": 0, "message": "ok", "data": {...} }

code 为 0 表示成功，非 0 前端自动弹错误提示。

## 六、真实 IP 是怎么拿到的

Nginx 反代之后，FastAPI 里 request.client.host 拿到的是 Docker 内网 IP（如 172.18.0.2），
不是访客真实公网 IP。所以：

1. nginx/default.conf 的 location /api/ 中必须配置：
       proxy_set_header X-Real-IP $remote_addr;
       proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
2. web-back/app/security.py 的 get_client_ip() 按优先级读取：
       X-Forwarded-For 第一段  ->  X-Real-IP  ->  request.client.host

## 七、本地开发

需要本机已装 Node.js、Python 3.11、MySQL 8.0。

### 1. 启动后端

    cd web-back
    python -m venv venv
    venv\Scripts\activate
    pip install -r requirements.txt
    copy .env.example .env      # 本地开发把 DB_HOST 改成 localhost
    uvicorn app.main:app --reload --port 8000

接口文档（FastAPI 自动生成）：http://localhost:8000/docs

### 2. 启动官网

    cd web-pc
    npm install
    npm run serve

访问 http://localhost:8080 ，/api 已代理到 8000。

### 3. 启动后台

    cd web-front
    npm install
    npm run serve

注意：因为 publicPath 是 /admin/，本地访问地址是
http://localhost:8081/admin/  （不是根路径，直接访问 8081 会 404）

## 八、服务器部署

本节为旧推流点击追踪项目的部署流程；新项目 web-diy 的功能说明与部署顺序见第十二节。

服务器：腾讯云 Lighthouse，IP 124.220.135.116，域名 www.base-room.cn

### 第 1 步：本地推送代码

    cd D:\personal\project\my-project
    powershell -ExecutionPolicy Bypass -File .\init-git.ps1

会推送到 admin-web 同一仓库的 my-project 分支，不影响 main。

### 第 2 步：服务器拉取代码

    ssh root@124.220.135.116
    cd /www
    git clone -b my-project git@github.com:TY-baby/admin-web.git my-project

### 第 3 步：下线旧的 admin-web 部署（释放 80 端口）

    cd /www/my-project
    chmod +x stop-admin-web.sh deploy.sh
    ./stop-admin-web.sh

### 第 4 步：部署 my-project

    ./deploy.sh

首次构建需拉取 mysql/node/python/nginx 镜像，约 5-15 分钟。

### 第 5 步：放行防火墙端口

腾讯云控制台 -> 实例 -> 防火墙，放行 TCP 80、8000。

### 第 6 步：验证

| 验证项 | 地址 | 预期 |
|---|---|---|
| 官网 | http://www.base-room.cn/ | 显示首页与新闻推送条 |
| 后台 | http://www.base-room.cn/admin/ | 显示科技感登录页 |
| 接口 | http://www.base-room.cn/api/health | {"status":"ok"} |
| 登录 | admin / 123456 | 进入交易信息页 |

演示流程：先在官网点几条新闻（会新开窗口），再登录后台刷新交易信息，
即可看到点击次数、点击时间、IP、费用的实时统计。

## 九、日常更新发版

本地：

    git add -A
    git commit -m "feat: 描述本次修改"
    git push origin my-project

服务器：

    cd /www/my-project
    git pull origin my-project
    ./deploy.sh

只更新单个服务：

    docker-compose up -d --build backend     # 只重建后端
    docker-compose up -d --build frontend    # 只重建前端

## 十、常用运维命令

    docker-compose ps                          # 查看容器状态
    docker-compose logs -f backend             # 跟踪后端日志
    docker logs my-project-backend --tail=50   # 看最近 50 行
    docker exec -it my-project-db mysql -u my_user -pmy_pass_2026 my_project
    docker image prune -f                      # 清理悬空镜像

进数据库后常用查询：

    SELECT COUNT(*) FROM click_log;
    SELECT title, COUNT(*) c FROM click_log GROUP BY title ORDER BY c DESC;
    SELECT * FROM click_log ORDER BY click_time DESC LIMIT 20;

## 十一、故障排查

### 后台 /admin/ 白屏
检查 web-front 的 publicPath 是否为 '/admin/'，且已重新 build。
浏览器 F12 看静态资源请求路径是否带 /admin/ 前缀。

### 后台刷新页面 404
nginx 的 location /admin/ 缺少 try_files 回退到 /admin/index.html。

### 交易信息里 IP 是 172.x 内网地址
nginx 的 /api/ 没有配 proxy_set_header X-Forwarded-For，补上后重建 frontend。

### 点击次数一直是 0
1. 浏览器 F12 -> Network 看 POST /api/click 是否 200
2. docker logs my-project-backend 看有无 [CLICK] 日志
3. 进数据库 SELECT COUNT(*) FROM click_log 确认是否落库

### 后端启动报数据库连接失败
docker-compose ps 看 db 是否 healthy。后端有 20 次 x 3 秒的重试等待，
一般会自动恢复；仍失败则检查 .env / compose 里的 DB_HOST 是否为 db。

### 80 端口被占用，frontend 起不来
说明 admin-web 还没下线，执行 ./stop-admin-web.sh。

## 十二、web-diy —— DIY 在线设计编辑器（新项目）

参考「U亲网 DIY 在线设计」演示页（摆台 20×25.2cm 定制）1:1 还原布局与交互。
模板版式、蒙版/边框/贴纸 SVG、背景纹理全部为代码原创绘制，未使用第三方图片资产。

### 1. 功能说明

| 模块 | 功能 |
|---|---|
| 编辑器主页 #/2 | 顶栏：更换模板 / 照片一键全显 / 内页排序 / 没设计完保存 / 设计完了提交 |
| 左侧七标签 | 照片 / 蒙版 / 边框 / 背景 / 文字 / 装饰 / 艺术字 |
| 照片面板 | 添加照片（多选上传）、智能排版、品红建议统计、绿色已用角标、隐藏已使用 |
| 画布 | Fabric.js 拖拽/缩放/旋转，红色选框，浮动工具条（裁剪照片/移除蒙版&边框/删除） |
| 裁剪浮层 | 全黑背景，取消/确定，缩放滑杆，全显/充满/左转/右转，拖拽平移 |
| 素材库 | 蒙版 10 种、边框 10 种、背景 11 种、装饰贴纸 13 种、艺术字 8 种；文字支持横排/竖排（竖排列从右到左） |
| 多页管理 | 底部橙框页缩略图条（1_0 标签+箭头）、换页面板（添加/复制/删除页）、内页排序拖拽 |
| 模板页 #/3 | 38 个分类 86 套模板，分类列表+缩略图网格+「点我加载更多」，卡片标注照片数 |
| 周年纪念数字模板 | 一~十二周年灰色大数字轮廓，笔画内命中测试散布相机照片槽（单数字 13 槽/双数字 20 槽），右侧纪念日文案列+皇冠装饰 |
| 我的作品 | 保存 / 继续编辑 / 删除；提交生成订单记录 |
| 草稿 | localStorage 自动暂存，刷新不丢 |

### 2. 目录结构

    web-diy/
    ├── docker-compose.yml        # 两服务编排：FastAPI + Nginx（SQLite 无需独立数据库容器）
    ├── deploy.sh                 # 一键部署（含旧项目占用前置检查）
    ├── front/                    # Vue2 + Fabric.js 编辑器
    │   ├── Dockerfile            # node16 构建 -> nginx 托管
    │   ├── nginx.conf            # / 托管前端，/api/ 反代 backend:8000
    │   └── src/
    │       ├── views/            # Editor(#2) / Templates(#3) / Works
    │       ├── components/       # 顶栏/七面板/画布/裁剪浮层/页码条/换页面板
    │       └── editor/           # 画布引擎 engine.js / 模板库 templates.js / 素材库 assets.js
    └── back/                     # FastAPI + SQLite
        ├── Dockerfile
        └── app/main.py           # 作品/订单接口，建表自动完成

### 3. 接口清单

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | /api/health | 健康检查 |
| GET | /api/works | 作品列表（id/名称/缩略图/更新时间） |
| GET | /api/works/{id} | 作品完整数据 |
| POST | /api/works | 保存/更新作品（带 id 为更新） |
| DELETE | /api/works/{id} | 删除作品 |
| POST | /api/submit | 提交设计，生成订单 |

统一响应体与旧项目一致：{ "code": 0, "message": "ok", "data": {...} }。
数据库为 SQLite（works / orders 两张表，首次启动自动创建），容器内路径 /data/diy.db。

### 4. 本地开发

后端（可复用 web-back 的 venv，依赖相同）：

    cd web-diy\back
    ..\..\web-back\venv\Scripts\python.exe -m uvicorn app.main:app --port 8000

前端：

    cd web-diy\front
    npm install
    npm run serve

访问 http://localhost:8082/#/2 ，/api 已代理到 8000。
自动化验证钩子：URL 加 ?diytest=1 会注入一张程序生成的示例照片（仅 dev 环境生效，生产构建自动剔除）。

### 5. 服务器部署（顺序重要）

第 1 步 本地推送：

    git add -A
    git commit -m "feat: web-diy DIY 在线设计编辑器"
    git push origin my-project

第 2 步 服务器拉取：

    ssh root@124.220.135.116
    cd /www/my-project
    git pull origin my-project
    chmod +x stop-my-project.sh web-diy/deploy.sh

第 3 步 停旧项目（必须先于部署）：

    ./stop-my-project.sh

第 4 步 部署新项目：

    cd web-diy
    ./deploy.sh

第 5 步 验证：

| 验证项 | 地址 | 预期 |
|---|---|---|
| 编辑器 | http://www.base-room.cn/#/2 | 灰工作区+白页画布+左侧七标签 |
| 模板页 | http://www.base-room.cn/#/3 | 分类列表+模板缩略图网格 |
| 接口 | http://www.base-room.cn/api/health | {"code":0,...} |
| 保存链路 | 顶栏保存 -> 我的作品 | 出现作品卡片，可继续编辑 |

顺序说明：

1. 必须先 stop-my-project.sh 再 web-diy/deploy.sh：两套 compose 都占用 80 与 8000，
   顺序反了新容器会报 port is already allocated。
2. deploy.sh 已加前置检查：检测到 my-project-frontend 仍在运行会直接拒绝并提示先执行 stop 脚本。
3. 两项目容器名/数据卷/网络完全独立（my-project-* 与 diy-*），stop 脚本只清旧容器，不会误删新项目。
4. 旧项目下线后域名根路径由 web-diy 接管，旧官网 / 与后台 /admin/ 不再提供服务。
5. .gitattributes 已约定 *.sh text eol=lf，服务器 checkout 不会出现 CRLF 导致的脚本报错。
6. 服务器 docker 29+（containerd 镜像存储）下 compose v1（docker-compose 1.29.2）会挂死或报
   "No such image" 后交互提问失败；deploy.sh 已自动优先使用 compose v2（docker compose），
   无 v2 时回退 v1 并禁用 buildkit。手动运维也请用 docker compose。

### 6. 日常运维

    cd /www/my-project/web-diy
    docker compose ps                          # 容器状态
    docker compose logs -f backend             # 后端日志
    docker compose up -d --build frontend      # 只重建前端
    docker compose up -d --build backend       # 只重建后端

数据备份（SQLite 在数据卷 web-diy_diy_data 中）：

    docker run --rm -v web-diy_diy_data:/data -v $(pwd):/backup alpine cp /data/diy.db /backup/diy.db

### 7. 已知无害提示

构建时 style0 export warning 为 vue-loader 17 + Vue 2.7 组合的表面提示，
CSS 正常产出（与 web-front 现有组合一致），不影响样式与功能。

### 8. HTTPS（宿主机 nginx TLS 终结）

架构：宿主机 nginx 监听 80/443，反代到前端容器回环端口 127.0.0.1:8080
（docker-compose.yml 中 frontend 不再直接占 80）。域名 HTTP 301 到 HTTPS，IP 直连 HTTP 保持可用。
配置文件入库：nginx/base-room-https.conf（含安装与签发命令注释）。

    # 证书（Let's Encrypt，certbot webroot 经 80 口 ACME 挑战）
    certbot certificates                          # 查看有效期
    certbot renew --dry-run                       # 续期演练
    systemctl list-timers certbot.timer           # 自动续期定时器
    # 续期成功后自动 reload 宿主机 nginx：
    # /etc/letsencrypt/renewal-hooks/deploy/reload-nginx.sh

注意：腾讯云安全组需放行 443；容器重建（deploy.sh）不影响宿主机 nginx 与证书。
HTTP 站点下载时 Chrome 的 insecure connection 提示在上 HTTPS 后消除。