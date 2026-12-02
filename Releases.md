<img src="https://capsule-render.vercel.app/api?type=waving&color=gradient&height=300&section=header&text=YunX-Desktop&desc=%E4%BA%91%E6%9E%90%20%C2%B7%20%E7%BD%91%E7%9B%98%E5%88%86%E4%BA%AB%E9%93%BE%E6%8E%A5%E8%A7%A3%E6%9E%90%E4%B8%8E%E9%AB%98%E9%80%9F%E4%B8%8B%E8%BD%BD&fontSize=64&fontColor=ffffff&descSize=16&animation=fadeIn&fontAlignY=40&descAlignY=55" />

# 云析桌面版 v1.3.6

> 发布日期：2026-12-02
> 安卓版：CYQawa/YunX ｜ 桌面版：tidain/YunX-Desktop

## 修复：切换主账号后网盘仍显示旧账号内容

同一网盘登录多个账号时，点另一个账号「设为主账号」后，取链与下载已经切到新账号，但网盘页的**文件列表、目录路径、左侧目录树、空间用量**仍停留在旧账号，看起来像「切换没生效」。

根因是各网盘浏览状态只在应用启动时加载一次，而「设为主账号」只改了账号表里的标记，没有通知这些界面重载。本次修复覆盖全部 10 个平台：

- **切换后自动重载**：设为主账号、退出后重新登录、直接重登，都会把列表、目录树、空间用量重置并按新账号重新拉取。
- **目录树同步清空**：旧账号的目录在新账号下没有意义，切换后整棵树重新加载，不再残留上一账号的分支。
- **多选与弹窗复位**：切换时清掉多选、文件操作菜单、移动目标浏览、下载确认等临时状态，避免误操作到旧账号的文件。

## 修复：部分平台切号后仍用旧账号凭证

- **百度网盘**：`bdstoken` 缓存跨账号复用会让新账号的列表请求报 `errno=-6`，现在切换时清空。
- **迅雷网盘**：`access_token`、用户 ID 与验证码缓存残留旧账号，切号后请求仍以旧身份发出，现在一并清空。
- **蓝奏云优享版**：设备标识（uuid）缓存优先级反了，切号后仍带旧账号 uuid，现改为账号优先于缓存。
- **夸克 / UC**：切换后重置 `__puus` 刷新节流，避免在节流窗口内跳过刷新、拿旧会话签名去请求。
- **光鸭云盘**：切换后重置 token 到期时间，避免把新账号的 token 误判为「仍在有效期内」。

## 系统要求

- Windows 10 / 11 x64

## 下载

<https://github.com/WDong12345/PanHub/releases>

- **便携版**：解压即用

- **安装版**：安装到 `%LOCALAPPDATA%\Programs\YunX-Desktop`

> 视频预览与 DASH 合轨所需的 FFmpeg、以及 P2P / 外部下载所需的 **Gopeed 引擎**均**不随安装包发布**，首次使用时可在应用内「引擎管理」一键下载（装到应用私有目录，不改系统环境变量）。

## 反馈

<https://github.com/WDong12345/PanHub/issues>
