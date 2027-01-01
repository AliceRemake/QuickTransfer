<p align="center"><img src="workshop/Contents/mods/QuickTransfer/42/icon.png" width="96" alt="QuickTransfer icon"></p>

# QuickTransfer

Speeds up item transfers on Project Zomboid Build 42 **multiplayer** servers with one server-side speed multiplier.

## How it works

1. When the server starts, the configured speed multiplier is loaded from the sandbox options, defaulting to 1.
2. On every item transfer, the server divides the vanilla transfer duration by that speed.
3. Weight, traits, capacity checks, transaction validation, packets and other timed actions stay vanilla.

## Who needs it

- **SP**: inert.
- **MP Host**: install ZombieBuddy, enable QuickTransfer, and set Speed in Sandbox Options.
- **MP Client**: subscribe to QuickTransfer and ZombieBuddy on Steam Workshop; no settings needed.

## Install & configure

- **Steam Workshop**: subscribe to QuickTransfer and ZombieBuddy, then enable both in the server's mod list.
- **Sandbox Options → QuickTransfer → Speed**: integer, default `1`, range `1`–`1000`.
  - `1` = vanilla, `2` = 2x faster, `1000` = 1000x faster.
  - Takes effect when the server/world starts; missing or unreadable values fall back to `1`. No local files are read or written.

## Uninstall

Disable or remove QuickTransfer in the server's mod list.

## Thanks

- [ZombieBuddy](https://github.com/zed-0xff/ZombieBuddy) by zed-0xff

## License

[MIT](LICENSE) © 2026 AliceRemake
