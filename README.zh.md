<p align="center"><img src="workshop/Contents/mods/QuickTransfer/42/icon.png" width="96" alt="QuickTransfer 图标"></p>

# QuickTransfer

[English](README.md) | 简体中文

[![GitHub](https://img.shields.io/badge/GitHub-QuickTransfer-181717?style=plastic&logo=github)](https://github.com/AliceRemake/QuickTransfer) [![Release](https://img.shields.io/github/v/release/AliceRemake/QuickTransfer?style=plastic)](https://github.com/AliceRemake/QuickTransfer/releases/latest) [![License](https://img.shields.io/github/license/AliceRemake/QuickTransfer?style=plastic)](LICENSE)

通过一个服务端速度倍率，加快 Project Zomboid Build 42 **多人**服务器上的物品转移。

## 适用对象

- **单人游戏**：无效。
- **多人主机**：有效。
- **多人客户端**：无效。

## 工作原理

1. 服务器启动时，从沙盒选项中读取速度倍率，默认为 1。
2. 每次物品转移时，服务器将原版转移耗时除以该速度倍率。
3. 重量、特质、容量检查、交易校验、数据包及其他耗时行为均保持原版。

## 安装与配置

1. 在 Steam 创意工坊订阅 QuickTransfer 和 ZombieBuddy，然后在服务器模组列表中启用两者。
2. 将 `ProjectZomboid64.bat.txt` 从 `...\steamapps\workshop\content\108600\3867814328\mods\QuickTransfer\42\` 复制到 `...\steamapps\common\ProjectZomboid\`，重命名为 `ProjectZomboid64.bat` 并替换旧 bat 文件（与 `ProjectZomboid64.exe` 同级）。
3. 在 Steam 中选择 **Alternate Launch**。
4. 设置 **沙盒选项 → 快速转移 → 速度倍率**（整数，`1`–`1000`，默认 `1`）。

## 卸载

在服务器模组列表中禁用或移除 QuickTransfer。

## 致谢

- [ZombieBuddy](https://github.com/zed-0xff/ZombieBuddy)，作者 zed-0xff

## 许可证

[MIT](LICENSE) © 2026 AliceRemake
## 更新日志

### 1.0.6

- 将 Steam 创意工坊说明以 BBCode 形式移入 `workshop/workshop.txt`，并移除 `workshop.bbcode`。
- 在 `workshop.txt` 中添加创意工坊物品 ID。
- 为两个 README 添加更新日志。

### 1.0.5

- 在 `ProjectZomboid64.bat.txt` 中以分离方式启动游戏，使控制台窗口关闭。
- 移除重复的 `workshop/ProjectZomboid64.bat`。

### 1.0.4

- 将启动器模板重命名为 `ProjectZomboid64.bat.txt`。

### 1.0.3

- 将启动器模板移入模组版本文件夹。
- 更新 Steam 创意工坊安装路径。

### 1.0.2

- 更新模组元数据。

### 1.0.1

- 修订 README 安装步骤和适用对象说明。
- 添加启动器设置说明。

### 1.0.0

- 初始版本。
