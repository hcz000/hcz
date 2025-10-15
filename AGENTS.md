b# Repository Guidelines

## 项目结构与模块组织
- 单模块 Maven 项目：`one/`。
- 源码：`one/src/main/java/`。关键包：
  - `socket.codec` 自定义协议与编解码。
  - `socket.serialization` 序列化（默认 JSON）。
  - `socket.service` Netty 服务端（`Server`、处理器）。
  - `socket.client` Netty 客户端。
  - `service` 示例服务接口与实现。
  - `common` 请求上下文与常量。
- 构建产物：`one/target/`（`classes/`、jar）。

## 构建、测试与本地运行
- 构建：`mvn -f one/pom.xml clean package -DskipTests`
- 测试：`mvn -f one/pom.xml test`（当前未提供用例，建议补充）。
- 运行（推荐 IDE）：直接运行 `socket.service.Server` 与 `socket.client.Client` 的 `main`。
- 运行（命令行，可选）：`mvn -f one/pom.xml -Dexec.mainClass=socket.service.Server exec:java`；客户端同理。若报未找到插件，请在 `pom.xml` 添加 `exec-maven-plugin` 或使用 IDE。

## 编码风格与命名规范
- Java 8；4 空格缩进；UTF‑8。
- 包名小写；类/接口用大驼峰；必要时接口可 `I` 前缀（如 `IHelloService`）。
- 使用 SLF4J 记录日志；避免 `System.out.println`。
- 协议/序列化改动需同步更新 `socket.codec`、`socket.serialization` 与 `common.constants`。

## 测试指南
- 目录：`one/src/test/java/`；框架建议 JUnit 5。
- 命名：类以 `*Test` 结尾，方法描述行为（如 `shouldEncodeHeader()`）。
- 覆盖核心路径：协议头解析、编码器/解码器、客户端/服务端处理器。

## 提交与 PR 规范
- 提交信息采用 Conventional Commits：`feat: ...`、`fix: ...`、`refactor: ...`、`test: ...`。
- PR 必须包含：变更说明、影响范围、验证步骤/日志、关联 Issue、必要截图。
- 保持小步变更，并确保 `mvn clean package` 可通过。

## 安全与配置
- 端口默认 `8081`（见 `socket.service.Server#main`）；修改需同步客户端。
- 协议常量位于 `common.constants.ProtocolConstants`；变更需保证前后端一致。

