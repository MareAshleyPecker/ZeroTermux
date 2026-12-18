# ZeroTermux Fork

本仓库是 [hanxinhao000/ZeroTermux](https://github.com/hanxinhao000/ZeroTermux) 的 fork，仅维护少量差异功能。

原项目的使用说明、功能列表、联系方式、声明与致谢等内容请查看上游仓库：
https://github.com/hanxinhao000/ZeroTermux

## 本 fork 的改动

- 修复内部通道 X11 输入法空指针导致的崩溃
- 修复顶部黑边显示问题
- 移除全部 AI 功能及相关入口、设置和依赖
- 终端支持左右滑动查看超宽内容（可在设置中开关）
- 新增锁定竖屏设置（可在设置中开关）
- 版本号跟随上游，当前版本：`0.118.3.65`

## 下载

Release 页面提供 Debug 与 Release 两种构建：
https://github.com/MareAshleyPecker/ZeroTermux/releases

## 构建

需要 JDK 17 与 Android SDK：

```bash
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
```

其余内容请以 [上游 ZeroTermux](https://github.com/hanxinhao000/ZeroTermux) 为准。
