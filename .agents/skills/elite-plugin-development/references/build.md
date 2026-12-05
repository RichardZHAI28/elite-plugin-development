# 构建与验证

- 查看 Java、Maven 和目标平台版本。随包 `myNavbar` POM 的编译目标是 Java 8，`elibot-plugin-api` 和 `elibot-lang` 由平台提供，依赖为 `provided`。升级前核对目标主机支持的 API 版本以及项目已有兼容性约定。
- 在 SDK 解压根目录检查 `install.sh`，需要补齐依赖时用它安装 SDK API、辅助依赖和 archetype 到本地 Maven 仓库。SDK 自带开发环境部署脚本 `envDeployment.sh`，已有工具链时按实际缺项处理。
- 新项目可从 SDK 根目录运行 `bash newELICO.sh`，用脚本选择 API 版本并填入项目标识。脚本把项目建在 `user_elicos/` 下，实际项目 POM 和生成文件可用于核验结果。
- 在包含目标插件 `pom.xml` 的目录执行 `mvn clean package`。随包导航栏示例在 `package` 阶段将 OSGi JAR 复制为同名 `.elico`，输出在 `target/`。按实际 POM 确认输出，检查 `META-INF/MANIFEST.MF` 的 `Bundle-Activator`、`Bundle-Category`、`Bundle-ApiVersion` 和包导入，再确认贡献类及所需资源在包内。
- 有匹配版本的 ELISIM 时，可导入生成的 `.elico`，检查服务能否启动、扩展点是否出现、交互及重开后状态是否符合预期。任务节点同时检查正常与未配置状态、撤销重做及生成脚本。构建与模拟器验证分别记录。样例 POM 还包含安装相关 profile，使用前核对目标与副作用。
