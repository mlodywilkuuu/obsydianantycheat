# OBSIDIAN

**A Minecraft AntiCheat project by Silent Mountain.**

OBSIDIAN is a Spigot-focused AntiCheat project built around configurable checks, staff alerts and conservative detection logic.

## Version 1.0.0

This initial code release includes the plugin foundation, staff alerts, violation tracking and an alert-only KillAura heuristic. It does not automatically kick or ban players.

## Features

- Spigot plugin entry point and Maven build.
- Commands: /obsidian help, /obsidian status, /obsidian alerts, /obsidian reload.
- Configurable staff alerts.
- Violation-level tracking.
- Initial KillAura heuristic: repeated hits against multiple distinct entities in one server tick.
- No automatic punishments.

## Compatibility

The project currently compiles against the Spigot API **1.8.8** and targets Java 8 bytecode. This is a compatibility starting point, not a guarantee of support for every Minecraft version. Test on each target server version before production use.

## Build

Requirements: JDK 8 or newer and Maven 3.8+.

    mvn clean package

The plugin JAR will be generated in target/OBSIDIAN-1.0.0.jar.

## Installation

1. Build the project.
2. Copy target/OBSIDIAN-1.0.0.jar into the server's plugins directory.
3. Start the Spigot server.
4. Configure plugins/OBSIDIAN/config.yml.
5. Grant staff the obsidian.alerts permission.

## Commands

| Command | Description |
| --- | --- |
| /obsidian help | Show available commands |
| /obsidian status | Show plugin and check status |
| /obsidian alerts | Toggle your staff alerts |
| /obsidian reload | Reload configuration (admin) |

## Permissions

| Permission | Default | Description |
| --- | --- | --- |
| obsidian.admin | OP | Reload configuration |
| obsidian.alerts | OP | Receive and toggle alerts |

## Detection notes

The initial KillAura check is a heuristic, not definitive proof of cheating. It reports repeated bursts of hits against several distinct entities within one server tick. Custom combat plugins, server lag, and unusual gameplay can affect results. Staff should review alerts before taking action.

No automatic punishments are implemented.

## Developer

Created and developed by **Silent Mountain**.

- [GitHub](https://github.com/mlodywilkuuu/obsydianantycheat)
- [Facebook](https://www.facebook.com/profile.php?id=61596807077016&locale=pl_PL)
- [Instagram](https://www.instagram.com/silentmountainstudio/)
- [Discord](https://discord.gg/St2nCmn7VT)
