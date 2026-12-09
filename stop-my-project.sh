#!/bin/bash
set -e
echo "=== 下线 my-project (推流点击追踪系统) 部署 ==="
if [ -d /www/my-project ]; then
  echo "[1/3] 停止 /www/my-project 容器（保留数据库数据卷）..."
  cd /www/my-project
  docker-compose down || true
else
  echo "[1/3] 未找到 /www/my-project，跳过"
fi
echo "[2/3] 清理残留容器..."
docker rm -f my-project-frontend my-project-backend my-project-db 2>/dev/null || true
echo "[3/3] 清理悬空镜像..."
docker image prune -f
echo "=== my-project 已下线，端口 80/8000/3307 已释放 ==="
echo "彻底清除数据: cd /www/my-project && docker-compose down -v"
