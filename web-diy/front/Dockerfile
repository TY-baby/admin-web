# 阶段一：构建前端
FROM node:16-alpine AS build
WORKDIR /build
COPY package.json ./
RUN npm install --no-audit --no-fund --registry=https://registry.npmmirror.com
COPY public ./public
COPY src ./src
COPY vue.config.js ./
RUN npm run build

# 阶段二：Nginx 托管 + API 反代
FROM nginx:alpine
COPY --from=build /build/dist /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80
