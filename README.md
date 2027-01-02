<p align="center"><img src="workshop/Contents/mods/QuickTransfer/42/icon.png" width="96" alt="QuickTransfer icon"></p>

# QuickTransfer

English | [简体中文](README.zh.md)

[![GitHub](https://img.shields.io/badge/GitHub-QuickTransfer-181717?style=plastic&logo=github)](https://github.com/AliceRemake/QuickTransfer) [![Release](https://img.shields.io/github/v/release/AliceRemake/QuickTransfer?style=plastic)](https://github.com/AliceRemake/QuickTransfer/releases/latest) [![License](https://img.shields.io/github/license/AliceRemake/QuickTransfer?style=plastic)](LICENSE)

Speeds up item transfers on Project Zomboid Build 42 **multiplayer** servers with one server-side speed multiplier.

## Who needs it

- **SP**: no.
- **MP Host**: yes.
- **MP Client**: no.

## How it works

1. When the server starts, the configured speed multiplier is loaded from the sandbox options, defaulting to 1.
2. On every item transfer, the server divides the vanilla transfer duration by that speed.
3. Weight, traits, capacity checks, transaction validation, packets and other timed actions stay vanilla.

## Install & configure

1. Subscribe to QuickTransfer and ZombieBuddy on Steam Workshop, then enable both in the server's mod list.
2. Copy `ProjectZomboid64.bat.txt` from `...\steamapps\workshop\content\108600\3867814328\mods\QuickTransfer\42\` to `...\steamapps\common\ProjectZomboid\`, rename it to `ProjectZomboid64.bat` and replace the old bat file (next to `ProjectZomboid64.exe`).
3. Select **Alternate Launch** in Steam.
4. Set **Sandbox Options → QuickTransfer → Speed** (integer, `1`–`1000`, default `1`).

## Uninstall

Disable or remove QuickTransfer in the server's mod list.

## Thanks

- [ZombieBuddy](https://github.com/zed-0xff/ZombieBuddy) by zed-0xff

## License

[MIT](LICENSE) © 2026 AliceRemake

## Changelog

### 1.0.6

- Moved the Steam Workshop description into `workshop/workshop.txt` as BBCode and removed `workshop.bbcode`.
- Added the Workshop item ID to `workshop.txt`.
- Added changelogs to both READMEs.

### 1.0.5

- Launched the game detached in `ProjectZomboid64.bat.txt` so the console window closes.
- Removed the duplicate `workshop/ProjectZomboid64.bat`.

### 1.0.4

- Renamed the launcher template to `ProjectZomboid64.bat.txt`.

### 1.0.3

- Moved the launcher template into the mod version folder.
- Updated the Steam Workshop install path.

### 1.0.2

- Updated mod metadata.

### 1.0.1

- Revised README install steps and audience section.
- Added launcher setup instructions.

### 1.0.0

- Initial release.
