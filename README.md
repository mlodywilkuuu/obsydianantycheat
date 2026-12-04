# 🟣 OBSIDIAN

### ADVANCED MINECRAFT ANTICHEAT

**A project by Silent Mountain.**

![Platform](https://img.shields.io/badge/PLATFORM-SPIGOT-24202E?style=for-the-badge)
![Language](https://img.shields.io/badge/LANGUAGE-JAVA-8B5CF6?style=for-the-badge)
![Version](https://img.shields.io/badge/VERSION-1.0.0-6D28D9?style=for-the-badge)

---

## ✦ About OBSIDIAN

**OBSIDIAN** is a Minecraft AntiCheat project created and developed by **[Silent Mountain](https://www.instagram.com/silentmountainstudio/)**. It is designed to help server administrators identify suspicious behaviour through configurable checks and clear staff alerts.

## ⚔️ Version 1.0.0

The first code release establishes the plugin foundation and includes:

- Spigot plugin entry point, Maven build and default configuration.
- Staff alerts with per-player alert toggle.
- Violation Level (VL) tracking.
- Initial **KillAura** heuristic in alert-only mode.
- /obsidian help, /obsidian status, /obsidian alerts and /obsidian reload.
- GitHub Actions Maven build workflow.

**No automatic kicks or bans are implemented.** Detection alerts are evidence for staff review, not definitive proof of cheating.

## 🛡️ KillAura check

The initial heuristic looks for repeated attacks against at least three distinct entities within one server tick. It requires multiple suspicious bursts within a configurable time window before alerting staff.

This is deliberately conservative and can be affected by custom combat plugins, server lag or unusual gameplay. Review alerts before taking action.

Default settings in plugins/OBSIDIAN/config.yml:

    checks:
      killaura:
        enabled: true
        targets-per-tick: 3
        confirmations: 2
        confirmation-window-seconds: 10

Set enabled to false to disable this check.

## 📦 Build

**Requirements:** JDK 8+ and Maven 3.8+.

    mvn clean package

The resulting plugin JAR is:

    target/OBSIDIAN-1.0.0.jar

GitHub Actions also builds the project on pushes and pull requests to main. The generated JAR is uploaded as a workflow artifact.

## 🚀 Installation

1. Build the project with Maven or download the JAR artifact from a successful GitHub Actions build.
2. Place OBSIDIAN-1.0.0.jar in your server's plugins folder.
3. Start the server.
4. Configure plugins/OBSIDIAN/config.yml.
5. Give moderators the obsidian.alerts permission.

## ⌨️ Commands

| Command | Description |
|:---|:---|
| /obsidian help | Show available commands |
| /obsidian status | Show plugin and check status |
| /obsidian alerts | Toggle your staff alerts |
| /obsidian reload | Reload configuration (admin) |

## 🔐 Permissions

| Permission | Default | Description |
|:---|:---:|:---|
| obsidian.admin | OP | Access admin commands |
| obsidian.alerts | OP | Receive and toggle staff alerts |

## 🧩 Compatibility

The project currently compiles against **Spigot API 1.8.8** and targets **Java 8 bytecode**. This is the initial compatibility baseline, not a guarantee that every Minecraft version has been tested. Test on each target server version before production use.

## 🗺️ Planned checks

The following checks are planned for future development and should not be considered implemented in 1.0.0:

Reach · Fly · Speed · AutoClicker · NoFall · Scaffold · Velocity · Jesus · Timer

## 📥 Releases

[![Latest Release](https://img.shields.io/github/v/release/mlodywilkuuu/obsydianantycheat?style=for-the-badge&color=8B5CF6&label=LATEST%20VERSION)](https://github.com/mlodywilkuuu/obsydianantycheat/releases/latest)

[**Download latest published release**](https://github.com/mlodywilkuuu/obsydianantycheat/releases/latest) · [View all releases](https://github.com/mlodywilkuuu/obsydianantycheat/releases)

The badge follows the latest published GitHub Release. Publishing a GitHub Release is a separate step from committing source code.

## 🌐 Official Socials

[![Instagram](https://img.shields.io/badge/INSTAGRAM-FOLLOW_US-E4405F?style=for-the-badge&logo=instagram&logoColor=white)](https://www.instagram.com/silentmountainstudio/)

[![Facebook](https://img.shields.io/badge/FACEBOOK-FOLLOW_US-1877F2?style=for-the-badge&logo=facebook&logoColor=white)](https://www.facebook.com/profile.php?id=61596807077016&locale=pl_PL)

[![Discord](https://img.shields.io/badge/DISCORD-JOIN_COMMUNITY-5865F1?style=for-the-badge&logo=discord&logoColor=white)](https://discord.gg/St2nCmn7VT)

---

**OBSIDIAN** — created and developed by [Silent Mountain](https://www.instagram.com/silentmountainstudio/).
