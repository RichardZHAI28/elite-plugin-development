# 资料索引

从技能根目录读取随包资料，路径相对于 `SKILL.md`。

- `assets/SDK_2.16.1/` 是完整的本地 SDK 目录。SDK 示例位于 `samples/cn.elibot.plugin.samples.<示例名>/`。
- SDK 的 `eliteco/api/<版本>/` 保存公开 API。用 `elibot-plugin-api-<版本>-sources.jar` 或同版本 Javadoc 确认接口。脚本语言相关 API 查 `elibot-lang-<版本>-sources.jar`。
- `assets/中文/` 保存中文资料。优先查 `CS&ES&LS_Elite插件开发手册_Ver2.16.1.pdf`；脚本语法和内置函数查同目录的 `CS&ES&LS_脚本手册_Ver2.16.1.pdf`。

| 需求 | SDK 示例 | 中文开发手册 |
| --- | --- | --- |
| 项目、资源、服务注册和打包 | archetype 与任一示例的 POM | 第 2 章、§3.1–3.4 |
| 导航栏页面 | `myNavbar` | 第 6 章 |
| Swing 输入、消息、对话框等 | `myComponent` | §3.5 |
| 配置节点和配置变量 | `myConfiguration` | 第 4 章、§8.1.1 |
| 任务节点、变量和脚本生成 | `myCounter` | 第 5 章、§8.1.2 |
| 任务树、子节点、撤销重做 | `myCounter`、`myCircleMove` | §5.5 |
| 定制脚本函数 | `myFunction` | 第 4 章的配置节点生命周期，另查脚本手册 |
| Daemon 生命周期与 XML-RPC | `myDaemon` | 第 7 章 |
| 工具 I/O 锁 | `myToolIoLocker` | §8.3.1 |

对照示例时从 `Activator.java` 和项目 `pom.xml` 入手，再沿注册的服务定位界面和贡献类。根 README 的 `myFunction` 和 `myToolIoLocker` 小节末尾链接指向了 `myConfiguration`，按表中的真实目录读取。
