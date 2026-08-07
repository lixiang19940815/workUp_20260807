# 冥想睡眠 App · 全栈应用（Spring Boot + Vue SPA）

一个深空暗色 + 极光流体的冥想睡眠移动端 App。**一个仓库、一条命令部署**：

- 前端 `frontend/`（Vue 3 + Vite）源码已并入本仓库，CI / 容器构建时**自动** `npm run build` 并注入静态目录。
- 后端 `src/` 用 **Spring Boot 3**（Java 21）同时托管前端 SPA 与三个示例接口（`/api/report`、`/api/plan`、`/api/mix`）。
- 一个进程、一个端口（默认 `8080`，PaaS 注入 `PORT` 即生效）。

## 本地运行

```bash
# 直接跑已构建的 fat jar（需 JDK 17+）
java -jar target/meditation-sleep-backend-1.0.0.jar
# 打开 http://localhost:8080
```

> 仓库内已内置一份前端 `src/main/resources/static/`（兜底快照），所以即使不构建前端也能直接 `mvn package` 出可用 JAR。

## 改了前端后怎么更新

前端源码在 `frontend/`。只要 `git commit` 推送，CI 与平台会自动重新构建前端并打包，**无需手动拷 `dist`**：

```bash
# （可选）本地预览前端
cd frontend && npm install && npm run dev
# 提交后由 CI / Docker 自动构建并注入；如需本地打包 JAR：
cd frontend && npm install && npm run build && cp -r dist/* ../src/main/resources/static/
cd .. && mvn -DskipTests package
```

## 部署到公网（真实后端数据）

### Render（一键）

点击按钮，授权 GitHub 后会自动读取 `render.yaml` 并按 `Dockerfile` 构建（含前端自动构建）部署：

[![Deploy to Render](https://render.com/images/deploy-to-render-button.svg)](https://render.com/deploy?repo=https://github.com/lixiang19940815/workUp_20260807)

或手动：Render 控制台 → New → Blueprint → 选本仓库 → Create（Free 套餐即可）。
部署完成得到 `https://meditation-sleep-xxx.onrender.com`。

### Railway

Railway 控制台 → New Project → Deploy from GitHub repo → 选本仓库 → 自动读取 `railway.json` / `Dockerfile` 构建部署。
完成后得到 `https://meditation-sleep-xxx.up.railway.app`。

> 免费套餐通常会休眠（如 Render Free 约 15 分钟无请求后休眠），常驻需升级套餐或加保活请求。

## 接口示例

| 方法 | 路径 | 说明 |
|------|------|------|
| GET  | `/api/report` | 睡眠报告（分数、时长、入睡/觉醒次数） |
| GET  | `/api/plan`    | 今夜计划（起止时间、时长、提醒开关） |
| GET  | `/api/mix`     | 混音预设与音轨滑块 |

SPA 深链（`/report`、`/mix`、`/breath`）通过 `HomeController` 回退到 `index.html`，刷新不会 404。
