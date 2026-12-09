#!/bin/bash
set -e
cd "$(dirname "$0")"
echo "=== 部署 DIY 在线设计项目 (web-diy) ==="
echo "[1/3] 前置检查：旧项目是否已下线..."
if docker ps --format '{{.Names}}' | grep -q '^my-project-frontend$'; then
  echo "错误: 旧项目 my-project 仍在运行，占用 80/8000 端口。"
  echo "请先执行: cd /www/my-project && ./stop-my-project.sh"
  exit 1
fi
# 优先 compose v2：docker 29+（containerd 镜像存储）下 compose v1 会挂死/交互提示失败
if docker compose version >/dev/null 2>&1; then
  DC="docker compose"
else
  DC="docker-compose"
  export DOCKER_BUILDKIT=0 COMPOSE_DOCKER_CLI_BUILD=0
fi
echo "[2/3] 构建并启动容器（首次约 3-8 分钟，使用 $DC）..."
$DC up -d --build
echo "[3/3] 容器状态："
$DC ps
echo "=== 部署完成 ==="
echo "编辑器:   http://<服务器IP>/#/2"
echo "模板选择: http://<服务器IP>/#/3"
echo "接口健康: http://<服务器IP>/api/health"
echo "注意: 若 80 端口被其他程序占用，先释放后再执行本脚本"
