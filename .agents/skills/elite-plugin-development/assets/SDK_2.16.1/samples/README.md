# EliRobot 插件示例

本目录展示 plugin API 的典型用法，包括 configuration、component、daemon、movement、function、
tool IO 和 navbar 等扩展。示例用于 SDK 验证和开发参考，不是生产业务实现的事实来源。

## 约束

- 示例只能依赖公开 API，不能依赖平台 implementation 内部包。
- 公共 API 变化时同步更新受影响示例和 archetype。
- 不把 sample 中的简化错误处理直接复制到生产 process 插件。

## 验证

```bash
mvn -pl samples -am test
mvn -pl samples -am -DskipTests package
```

运行验证还需准备 SDK 依赖和本地 Felix 环境。
