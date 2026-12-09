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
echo "[2/3] 构建并启动容器（首次约 3-8 分钟）..."
docker-compose up -d --build
echo "[3/3] 容器状态："
docker-compose ps
echo "=== 部署完成 ==="
echo "编辑器:   http://<服务器IP>/#/2"
echo "模板选择: http://<服务器IP>/#/3"
echo "接口健康: http://<服务器IP>/api/health"
echo "注意: 若 80 端口被其他程序占用，先释放后再执行本脚本"
