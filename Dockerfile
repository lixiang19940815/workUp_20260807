# 阶段 1：构建前端 Vue SPA
FROM node:20-alpine AS frontend
WORKDIR /frontend
COPY frontend/package*.json ./
RUN npm ci || npm install
COPY frontend/ ./
RUN npm run build

# 阶段 2：把前端产物注入 Spring 静态目录并打包 fat jar
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
# 预热依赖层（失败不影响主构建）
RUN mvn -B -q dependency:go-offline || true
COPY . .
# 用阶段 1 的产物覆盖 static（仓库内已提交的 static 作为本地兜底）
COPY --from=frontend /frontend/dist/ ./src/main/resources/static/
RUN mvn -B -q -DskipTests package

# 阶段 3：运行
FROM eclipse-temurin:21-jre
WORKDIR /app
# 只拷可执行 fat jar（已含前端 static 资源与所有依赖）
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
# server.port 读 ${PORT:8080}：PaaS 注入 PORT 即用，本地默认 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
