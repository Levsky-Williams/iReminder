# iReminder

iReminder 使用 Android WebView 打开 Apple 官方 iCloud Reminders 页面，并在用户开启后把网页中读取到的提醒事项转换为 Android 本地通知。应用不读取 Apple 密码，也不会向第三方服务器上传提醒内容。

## iCloud 地区

首次使用默认选择“中国大陆”。点击左下角地区按钮可切换“中国大陆”或“国际”，选择会持久化并重新加载对应网页。登录、双重认证和 Cookie 会继续由 Apple 官方网页处理。

## 语言与同步

应用界面随 Android 系统语言提供英文和简体中文资源。提醒标题和正文保持用户原文。解析支持常见中英文相对日期、绝对日期、12/24 小时制和基础每日、每周、每两周、每月、每年重复规则。iCloud 网页是动态界面，Apple 改动 DOM 后可能需要更新解析器。同步在打开应用或手动点击同步时执行，当前不提供后台自动同步或 Apple 推送。

## GitHub Actions 与 APK

`.github/workflows/build-apk.yml` 支持 push、Pull Request 和 `workflow_dispatch`。工作流在 GitHub Linux Runner 配置 JDK 17、Android SDK，执行 JVM 单元测试和 Debug 构建，并上传 APK 与测试报告。打开仓库的 Actions，选择 `Build and test APK`，点击 `Run workflow`，完成后在运行详情的 Artifacts 下载 APK。首次安装自行编译的 APK 可能无法覆盖原作者签名的 APK。

如需后续版本覆盖安装，可在 GitHub Secrets 保存 `IREMEMINDER_STORE_FILE` 对应的 keystore 文件路径、`IREMEMINDER_STORE_PASSWORD`、`IREMEMINDER_KEY_ALIAS` 和 `IREMEMINDER_KEY_PASSWORD`，并在工作流中安全地准备 keystore 文件。私钥和密码不要提交仓库或输出到日志。没有这些 Secrets 时 Debug 构建仍可用。

## 小米澎湃 OS

请在系统设置中允许通知、精确闹钟和自启动，并将 iReminder 的电池策略设为“不限制”。澎湃 OS 的后台清理、电池优化和通知分类可能延迟或阻止本地通知。Android 13 及以上需要通知权限，Android 12 及以上建议允许精确闹钟。

## 已知限制

提醒网页 DOM 和语言由 Apple 控制，未在所有账户、地区、网页版本和双重认证流程上验证。未实现后台自动同步和 Apple 官方推送。解析失败时保留已有闹钟，避免一次网页异常误删有效提醒。
