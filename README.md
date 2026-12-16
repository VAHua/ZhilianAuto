# 智联 Auto

智联招聘全自动投递与 AI 求职助手 · LSPosed / Zygisk 双模式 · Material 3 Expressive UI。

这是与 BOSS Auto 同一套逻辑的智联招聘版本，保留了控制端全部功能。

- 作者：**by.酷安：苏格拉没有底寻雾启示**
- 控制端包名：`io.github.vahuaer.zhilianhelper`
- 源码：https://github.com/VAHua/ZhilianAuto
- Release：https://github.com/VAHua/ZhilianAuto/releases/latest
- Xposed 仓库：https://github.com/Xposed-Modules-Repo/io.github.vahuaer.zhilianhelper
- 作用域：`com.zhaopin.social`（智联招聘）
- 环境：Android 8.0+ / LSPosed（或 Xposed）或 Magisk + Zygisk / 智联招聘

## 功能

与 BOSS 版一致，完整保留：

- 岗位名称包含词 / 排除词、岗位详情包含/排除关键词
- 地区模糊匹配、薪酬区间（支持 K / 万 / 千 / 元/月 / 元/天）
- 招聘者活跃状态多选过滤
- 官方经验要求、学历要求多选过滤（兼容智联常见标签：无需经验 / 应届毕业生 / 1年以下 / 初中及以下 / 中专 等）
- 公司黑名单、历史投递去重、同公司本地缓存去重、多套求职方案
- 自定义招呼语 / AI 生成自我介绍，首次沟通自动写入打招呼面板
- **简历中心**：PDF / DOCX / TXT 上传、多份简历、目标岗位关键词匹配、AI 分析核心技能 / 工作经验 / 教育背景
- **AI 设置**：DeepSeek / 硅基流动 / 火山引擎 / 阿里云百炼 / 讯飞星火 / 智谱 / Kimi / MiniMax / 百度千帆 / OpenAI / OpenRouter / 自定义接口
- **AI 聊天处理**：结合简历 + 岗位名 + 最近 20 条聊天记录生成回复
- **结构化判断**：继续沟通 / HR 已拒绝 / 婉拒 / 约面试 / 发简历；拒绝与婉拒只记录不回复
- **自动发简历**：HR 提到“简历/附件”时自动点击发送简历 / 同意，并按岗位匹配多份简历
- 投递记录与数据分析：近 7/14 天趋势、岗位分布 TOP5/TOP10、地区分布 TOP5/TOP10、状态统计
- Material 3 Expressive 控制端 UI（仪表盘 / 配置 / 简历 / 黑名单 / 关于）
- 悬浮控制窗、后台保活、随机延迟、运行时段、随机长休息、每日上限、官方上限提示停机
- GitHub Release 自动检测更新

## 智联招聘适配说明

智联招聘 App 的页面结构与 BOSS 直聘不同，当前版本采用：

- **通用视图树自动化**：扫描当前页面的文本 / 可点击节点，识别岗位卡片、职位详情页、聊天页
- **多按钮文案兼容**：立即投递 / 投递简历 / 立即申请 / 申请职位 / 立即沟通 / 继续沟通 / 聊一聊 / 聊一聊等
- **聊天页兼容**：发送 / 交换电话 / 交换微信 / 发简历 / 发送简历 / 附件简历等
- **Adapter 反射读取**：尝试从 RecyclerView Adapter 字段读取岗位信息；读不到时回退视图树
- **L2 后端直投**：智联招聘的加好友接口尚未适配，`DirectApplyHelper` 会返回不可用并由引擎自动回退 UI 自动点击
- **后台下一页刷新**：`F1ListRefresher` 为占位实现，通过滚动触发加载更多

> 智联招聘不同版本 UI 可能变化，部分按钮文案和卡片识别规则需要在真机上按实际界面微调。当前版本尚未在真机验证。

## 安装

### LSPosed 模式

1. 安装 `Zhilian_Auto_v1.0.0.apk`。
2. LSPosed 中启用「智联 Auto」并勾选作用域 **智联招聘（com.zhaopin.social）**。
3. 强制停止智联招聘。
4. 打开智联 Auto 配置规则并保存；按需上传简历、配置 AI。
5. 打开智联招聘职位列表页，在悬浮窗或控制端点击开始。

### Zygisk 独立模式

1. 刷入 `Zhilian_Auto_Zygisk_v1.0.0.zip`。
2. 重启手机。
3. 安装控制端 APK `Zhilian_Auto_v1.0.0.apk`。
4. 在 LSPosed 中停用智联 Auto 对智联招聘的作用域，避免重复 Hook。
5. 强制停止智联招聘，再打开。

> ⚠️ 不要同时启用同一应用的 LSPosed 版和 Zygisk 版。

## 构建

```powershell
cd zhilian
.\gradlew :app:assembleRelease
powershell -ExecutionPolicy Bypass -File tools/build_zygisk.ps1
```

Zygisk 首次构建需要 Android NDK `25.1.8937393` 与 CMake `3.22.1`。

## 安全建议

- 设备或账号已被平台限制时，本模块无法解除限制，请通过官方渠道申诉。
- 每日建议 20-40 次，间隔 4-9 秒，并开启随机长休息与运行时段。
- 不需要时关闭悬浮窗；LSPosed 中配合隐藏 / DenyList / Shamiko 使用。

## 相关项目与作者其他作品

- **BOSS 直聘版 Android 插件（BOSS Auto）**：[GitHub](https://github.com/VAHua/BossAuto) ｜ [最新 Release](https://github.com/VAHua/BossAuto/releases/latest) ｜ [Xposed 仓库](https://github.com/Xposed-Modules-Repo/io.github.vahuaer.bosshelper)
- **浏览器脚本 · BOSS海投助手**：[Greasy Fork](https://greasyfork.org/zh-CN/scripts/611004-boss%E6%B5%B7%E6%8A%95%E5%8A%A9%E6%89%8B) ｜ [ScriptCat](https://scriptcat.org/zh-CN/script-show-page/9655)
- **浏览器脚本 · 智联海投助手**：[Greasy Fork](https://greasyfork.org/zh-CN/scripts/611163-%E6%99%BA%E8%81%94%E6%B5%B7%E6%8A%95%E5%8A%A9%E6%89%8B) ｜ [ScriptCat](https://scriptcat.org/zh-CN/script-show-page/9670)

## 支持作者

如果这个项目对你有帮助，欢迎请作者喝杯咖啡。应用内「关于」页已内置微信与支付宝赞赏码。

## 开源致谢

- Xposed Framework / XposedBridge API（rovo89 及社区，Apache-2.0）
- LSPosed / LSPlant（LSPosed Developers，GPL-3.0 / LGPL-3.0）
- Dobby（LSPosed / jmpews，Apache-2.0）
- AndroidX / Jetpack Compose / Material Components（Google，Apache-2.0）
- Apache PDFBox Android（Tom Roush，Apache-2.0）
- Room、Kotlin、Kotlin Coroutines（Google / JetBrains，Apache-2.0）

本项目以 GPL-3.0 开源。
