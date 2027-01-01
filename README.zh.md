<p align="center"><img src="workshop/Contents/mods/QuickTransfer/42/icon.png" width="96" alt="QuickTransfer 图标"></p>

# QuickTransfer

通过一个服务端速度倍率，加快 Project Zomboid Build 42 **多人**服务器上的物品转移。

## 工作原理

1. 服务器启动时，从沙盒选项中读取速度倍率，默认为 1。
2. 每次物品转移时，服务器将原版转移耗时除以该速度倍率。
3. 重量、特质、容量检查、交易校验、数据包及其他耗时行为均保持原版。

## 适用对象

- **单人游戏**：不生效。
- **多人主机**：安装 ZombieBuddy，启用 QuickTransfer，并在沙盒选项中设置速度倍率。
- **多人客户端**：在 Steam 创意工坊订阅 QuickTransfer 和 ZombieBuddy；无需设置。

## 安装与配置

- **Steam 创意工坊**：订阅 QuickTransfer 和 ZombieBuddy，然后在服务器模组列表中启用两者。
- **沙盒选项 → 快速转移 → 速度倍率**：整数，默认 `1`，范围 `1`–`1000`。
  - 物品转移速度倍率：`1` = 原版，`2` = 快 2 倍，`1000` = 快 1000 倍；默认 `1`。
  - 在服务器/世界启动时生效；缺失或无法读取的值会回退为 `1`。不读取或写入任何本地文件。

## 卸载

在服务器模组列表中禁用或移除 QuickTransfer。

## 致谢

- [ZombieBuddy](https://github.com/zed-0xff/ZombieBuddy)，作者 zed-0xff

## 许可证

[MIT](LICENSE) © 2026 AliceRemake
