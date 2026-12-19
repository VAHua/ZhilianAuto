# Changelog

## [1.1.4] - 2026-12-19

### 修复
- **修复 Zygisk 独立版在 Android 16 / 17（API 36 / 37）上 LSPlant 初始化失败、DEX 载荷无法加载的问题**：
  - 新版 libart 不再通过 `.dynsym` 导出 `FixupStaticTrampolines`、`GarbageCollectCache`、`GetMethodShorty` 等 LSPlant 依赖的符号
  - API 36+ 上将 `FixupStaticTrampolines`、`GarbageCollectCache` / `DoCollection`、`MoveObsoleteMethod` 等非核心同步类 hook 降级为可选：符号缺失时输出 `optional hook group [...] is unavailable on sdk_int=...` 警告并继续初始化；API 35 及以下保持原有必需语义
  - 新增 `DoCollection`（`JitCodeCache`）候选 hook，兼容新版 ART 符号改名
  - `GetMethodShorty` 符号缺失时新增 JNI 反射兜底：根据方法返回类型与参数类型生成 shorty（构造函数返回 `V`），不再中断初始化
  - 初始化失败日志补充 hook 分组名与当前 `sdk_int`，便于通过日志定位具体缺失符号

## [1.1.3] - 2026-12-18

### 新增 / 优化
- **新增 OpenCode Go 服务商预设**：
  - 默认 Base URL：`https://opencode.ai/inference/go/openai/v1`（OpenCode Go 订阅专用 OpenAI 兼容接口，实际请求 `/chat/completions`），默认模型：`deepseek-v4.1-flash`
  - 按官方 Go 订阅页面（https://opencode.ai/zh/console/go ，2026-12）预置全部 31 个模型：DeepSeek V4.1 Flash 1214 / V4 Pro、Kimi K3 / K3.1 Pro、Gemini 4 Argon、Qwen4 Max / Qwen3.8 Max / Flash / Qwen3.7 Plus、Grok 4.7、GLM-5.4 / 5.3 / 5.3-Flash、MiniMax M4 / M3.1 Flash / M3、Step 5、GPT-6 Luna / GPT-5.6 Luna、Claude Haiku 5.5、Hy4 / Hy4 flash、MiMo-V2.6-Pro / Flash、LongCat-2.5、Muse Ember 1.1、Muse Spark 1.2 / 1.3 Contributor、Beam Contributor、Iceman Contributor Free、SubQ Savant 1.4 Free
  - 使用 OpenCode Console API Key（`oc_sk_` 开头）；未订阅 Go 时可在配置页手动将 Base URL 改为按量付费地址 `https://opencode.ai/inference/openai/v1`
  - 请求自动附带自有 `User-Agent: ZhilianAuto/1.1.3` 与稳定会话标识 `x-opencode-session: ses_...`，满足 OpenCode Go 客户端要求；同时省略部分思考模型不接受的自定义 `temperature`
- 配置页 AI 设置服务商列表文案同步补充 Gemini / OpenRouter / OpenCode Go

## [1.1.2] - 2026-12-17

### 新增 / 优化
- **仪表盘模块状态行新增运行模式检测**：
  - 根据 Hook 心跳携带的模式信息，区分显示“LSPosed 模式运行中 / Zygisk 模式运行中”及对应的已加载状态
  - 检测中或未检测到模块时保持原有提示；Zygisk 模式下额外提示可在 KernelSU WebUI 中开关 Hook
- **Zygisk 独立版新增 KSU WebUI（`standalone/module/webroot/index.html`）**：
  - 刷入 Zygisk 模块后，在 KernelSU 管理器模块详情中可直接打开 WebUI
  - 包含「首页 / 目标 / 关于」三个标签页：注入状态、已启用目标、目标安装状态、快捷重启目标应用、模块信息与设备信息
  - 提供“启用 Hook 注入”开关，实时写入 `/data/adb/modules/zhilian_auto_zygisk/hook_enabled`（`1` 开启 / `0` 关闭；文件不存在默认开启）
  - 原生 Zygisk 在目标应用 `preAppSpecialize` 阶段读取该开关，关闭后直接跳过 DEX 加载与 Hook 注入并卸载模块库；修改开关后重启目标应用生效
  - `tools/build_zygisk.ps1` 打包时自动将 `webroot/` 资源写入 Zygisk 模块 zip

## [1.1.1] - 2026-12-17

### 修复
- 修复 Miuix 底部弹窗（投递数据分析、保存方案、招聘者状态多选、AI 自我介绍、编辑简历、赞赏码预览等）点击“关闭 / 取消 / 完成 / 保存”、点击遮罩或按返回键无法关闭的问题
  - 原因：Miuix `SuperDialog` 通过全局 `MiuixPopupUtil` 管理弹层状态，只把 `show` 置为 `false` 并不会收起弹层
  - 现在所有弹窗统一调用 `MiuixPopupUtil.dismissDialog(show)` 关闭
- 优化返回手势 / 返回键逻辑：
  - 弹窗（投递数据分析、保存方案、招聘者状态多选、AI 自我介绍、编辑简历、赞赏码预览）打开时，返回手势优先关闭弹窗，不会触发页面返回
  - 底部导航只保留「仪表盘 + 当前二级页」两层：在配置 / 简历 / 黑名单 / 关于按返回会退出二级页回到仪表盘，在仪表盘按返回直接退出应用，不再回到上一次停留的标签页

## [1.1.0] - 2026-12-17

### 新增 / 优化
- **控制端 UI 全面重构为 Miuix（HyperOS / MIUI 风格）**：
  - 接入 Miuix 0.3.0，构建工具链升级至 Kotlin 2.0.21、Compose 编译器插件 2.0.21、Compose BOM 2024.09.03、KSP 2.0.21-1.0.28
  - 最低系统版本调整为 Android 8.0（API 26），与 README 说明一致
  - 新增统一 Miuix 组件层：页头、圆角卡片、分组卡片、胶囊 Chip、分段 Tab、主按钮 / 色调按钮 / 文字按钮、输入框、SuperSwitch 开关行、SuperCheckbox 复选行、SuperArrow 箭头行、SuperDialog 底部弹窗
  - 重做仪表盘：HyperOS 风格主控卡、模块检测状态、统计矩阵、投递分析卡片、日志筛选与日志列表
  - 重做配置页：7 个分组卡片、胶囊筛选器、模型预设 Chip、招聘者状态多选底部弹窗、保存方案弹窗
  - 重做简历页：简历卡片、AI 分析 / 生成自我介绍操作区、自我介绍与编辑底部弹窗
  - 重做黑名单页：分段 Tab 切换公司黑名单 / 已投递去重库
  - 重做关于页：作者卡片、赞赏码放大弹窗、版本更新卡、模块信息与开源致谢（新增 Miuix 致谢）
  - 状态栏 / 导航栏适配明暗主题，主题色改为 Miuix 默认蓝色，保留跟随系统深色模式
- README、关于页同步更新为 Miuix UI 说明

## [1.0.3] - 2026-12-17

### 修复
- **仪表盘模块状态改为每次进入重新检测**：此前 `hook_loaded` 标记会一直保留，即使在 LSPosed 中取消了智联招聘的作用域，仍会显示“模块已加载”
  - 每次进入仪表盘 / 从后台回到前台时，先清空历史心跳与加载标记，等待目标应用里的 Hook 重新上报一次新心跳（最多等待 5 秒）
  - 检测期间显示“正在检测模块状态...”；收到新心跳后显示“模块运行中”；5 秒内未收到新心跳则显示“未检测到模块”
  - Hook 心跳增加 `sent_at` 时间戳，控制端忽略本次检测开始前旧进程排队发出的过期心跳
  - Hook 心跳间隔由 5 秒缩短为 2.5 秒，进入目标应用后能更快完成检测

## [1.0.2] - 2026-12-17

### 修复
- 修复控制端缺少 `INTERNET` 权限导致 AI 测试连接、AI 分析、AI 回复与 GitHub 更新检测报错 `Permission denied (missing INTERNET permission?)` 的问题
- 补充 `ACCESS_NETWORK_STATE` 权限
- 允许自定义本地 HTTP 接口（如 Ollama / OneAPI）访问

### 新增 / 优化
- **按 2026-12 各厂商官方文档全面更新 AI 服务商与模型预设**：
  - DeepSeek 官方：`deepseek-flash`（V4.1 Flash）、`deepseek-v4-pro`（V4 Pro），移除已停用的 `deepseek-chat` / `deepseek-reasoner`
  - 硅基流动：DeepSeek V4.1 Flash / V4 Pro、GLM-5.3 / 5.3 Flash、Kimi K3、Qwen3.8 27B、Qwen3.6 35B A3B
  - 火山方舟：豆包 Seed 2.2 Turbo、Seed 2.1 Pro / Lite、DeepSeek V4.1 Flash / V4 Pro、GLM-5.4、Kimi K3.1 Pro
  - 讯飞星火：切换至星辰 MaaS 新地址 `https://maas-api.cn-huabei-1.xf-yun.com/v2`，内置 `spark-x2.6` / `spark-x2.6-4b` / `spark-x2.6-preview`
  - 阿里云百炼：Qwen3.7 Plus / Max、Qwen3.8 Flash / Max、Qwen4 Max、DeepSeek V4.1 Flash、Kimi K3.1 Pro、GLM-5.3
  - 智谱 AI：GLM-5.4、GLM-5.3、GLM-5.3 Flash / FlashX、GLM-4.7 Flash（免费）
  - 月之暗面 Kimi：Kimi K3.1 Pro、K3.1 Pro 高速版、Kimi K3
  - MiniMax：更换国内站地址为 `https://api.minimax.cn/v1`，内置 MiniMax M3.1 Flash、M4、M4 高速版、M3、DeepSeek Flash
  - 百度千帆：文心 ERNIE 5.5 Flash Preview、DeepSeek V4.1 Flash
  - OpenAI：GPT-6.2 Sol / Astra、GPT-6.3 Astra、GPT-6.1 Terra、GPT-6 Luna
  - **新增 Google Gemini**：使用官方 OpenAI 兼容地址 `https://generativelanguage.googleapis.com/v1beta/openai/`，内置 Gemini 4 Hydrogen / Neon / Carbon、Gemini 3.8 Flash、Gemini 3.6 Flash、Gemini 3.5 Flash-Lite
  - OpenRouter：同步为当前可用的 DeepSeek V4.1 Flash、GPT-6.2 Sol / 6.3 Astra、Gemini 4 Neon、Claude Sonnet 5.5、Kimi K3.1 Pro、GLM-5.4、Qwen3.8 Flash Next
- **适配默认开启深度思考的新一代模型**：DeepSeek / 火山方舟关闭思考，Kimi / MiniMax / 智谱 / OpenAI / Gemini 降低思考强度，百炼 Qwen 关闭思考；提高 AI 输出上限；连接测试在模型仅返回思考过程时也能正确判定为连接成功

## [1.0.1] - 2026-12-16

### 更新
- 新增应用图标与关于页图标 `zhilian.png`
- README 重写为与 BOSS Auto 一致的完整项目文档结构
- 新增「相关项目」与「友情链接」板块，互链 BOSS Auto 与两套浏览器脚本
- 修复发布脚本中文标题乱码

## [1.0.0] - 2026-12-16

### 初始版本
- 基于 BOSS Auto 同一套逻辑与 Material 3 Expressive 控制端，适配智联招聘（`com.zhaopin.social`）
- 保留全部控制端功能：
  - 岗位 / 详情关键词、地区、薪酬、招聘者状态、官方经验/学历筛选
  - 公司黑名单、历史投递去重、同公司本地缓存去重、多套求职方案
  - 简历中心：PDF / DOCX / TXT 上传、多份简历、AI 分析、自我介绍生成
  - AI 设置：DeepSeek / 硅基流动 / 火山引擎 / 阿里云百炼 / 讯飞星火 / 智谱 / Kimi / MiniMax / 百度千帆 / OpenAI / OpenRouter / 自定义
  - AI 聊天处理、最近 20 条聊天记录、结构化判断、拒绝只记录不回复、自动发简历
  - 投递记录与趋势 / 岗位 / 地区可视化分析
  - 悬浮控制窗、后台保活、防风控限流、GitHub Release 自动检测更新
  - LSPosed 与 Zygisk 独立版
- 智联招聘 Hook 适配：
  - 通用视图树岗位卡片扫描、职位详情与聊天页识别
  - 兼容“立即投递 / 投递简历 / 立即申请 / 聊一聊 / 立即沟通 / 继续沟通”等按钮
  - 兼容“发送 / 交换电话 / 交换微信 / 发简历 / 发送简历 / 附件简历”等聊天入口
  - L2 后端直投暂未适配，自动回退 UI 自动点击
  - 后台 F1 刷新为占位实现，通过滚动加载更多
  - 薪酬解析新增“千 / 元每月”格式

### 说明
- 智联招聘不同版本 UI 可能变化，需要在真机上按实际页面微调识别规则
- 本项目与智联招聘官方无任何关联，使用风险自负
