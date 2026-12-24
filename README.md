<div align="center">

# AutoTreeChop

**Break one log, chop the whole tree.**

[![Version](https://img.shields.io/modrinth/v/autotreechop?label=version&color=4c8c3f)](https://modrinth.com/plugin/autotreechop)
[![Downloads](https://img.shields.io/modrinth/dt/autotreechop?logo=modrinth&color=4c8c3f)](https://modrinth.com/plugin/autotreechop)
[![Servers](https://img.shields.io/bstats/servers/20053?color=8a5a2b)](https://bstats.org/plugin/bukkit/AutoTreeChop/20053)
[![Folia](https://img.shields.io/badge/Paper%20%7C%20Purpur%20%7C%20Folia-1.18.2%2B-8a5a2b)](https://modrinth.com/plugin/autotreechop/versions)
[![License](https://img.shields.io/badge/license-GPL--3.0-8a5a2b)](LICENSE)

[Modrinth](https://modrinth.com/plugin/autotreechop) | [Default config](https://github.com/milkteamc/AutoTreeChop/blob/master/src/main/resources/config.yml) | [API guide](docs/API.md) | [Matrix chat](https://matrix.to/#/#maoyue-dev:matrix.org)

![A player chops a whole tree by breaking one log](https://github.com/user-attachments/assets/7b556970-7c4c-4271-9016-4a4612895379)

</div>

AutoTreeChop lets players fell a whole tree by breaking a single log. It works asynchronously, clears the leaves, can plant a new sapling and respects your protection plugins. Each group gets its own daily limits and cooldown.

## Ways to start chopping

The server sets a default in `activation.mode`, and every player can pick their own with `/atc settings activation <mode>`.

| Mode | How a player uses it |
|---|---|
| `command` (default) | Turn it on or off with `/atc` |
| `sneak` | Hold sneak while breaking the log |
| `command-and-sneak` | `/atc` must be on and the player holds sneak |
| `hotkey` | Sneak and press the swap-hand key, normally <kbd>Shift</kbd> + <kbd>F</kbd>, to toggle |
| `disabled` | No new chops |

Before it chops something that may not be a tree, such as a log without leaves nearby or a wooden building, AutoTreeChop asks the player to confirm with `/atc confirm`.

## Limits and options

| Group | Uses per day | Blocks per day | Cooldown |
|---|---|---|---|
| `default` | 50 | 500 | 5 seconds |
| `vip` | No limit | No limit | 2 seconds |

These are the values in the default config. You can add your own groups, assign them with `autotreechop.group.<name>` and give them a priority.

- Leaf clearing, with a smart, a radius and an aggressive mode
- Replanting, optionally only when the player has a sapling
- SQLite by default, MySQL for bigger setups
- Chopped logs in Minecraft's mined-block statistics, off by default
- Messages in the language of the player

> [!TIP]
> For a small private server, set `lite-mode.enabled` to `true`. Players then need no permission setup, and there are no limits, cooldowns or protection checks.

## Supported plugins

| Kind | Plugins |
|---|---|
| Protection | WorldGuard, Residence, Lands, GriefPrevention, BlockLocker, LockettePro |
| Logging and drops | CoreProtect, Drop2Inventory and others that listen to block breaks |
| Text | PlaceholderAPI |

AutoTreeChop calls the block break event for every log by default, so most plugins that react to broken blocks work without changes.

## Commands

| Command | What it does |
|---|---|
| `/atc` | Toggle AutoTreeChop |
| `/atc confirm` | Confirm a pending chop after a safety warning |
| `/atc usage` | Show your daily usage |
| `/atc settings [setting] [value]` | View or change your personal settings |
| `/atc settings reset` | Go back to the server defaults |
| `/atc about` | Plugin info |

| Admin command | What it does |
|---|---|
| `/atc settings player <player> [setting] [value]` | View or change the settings of an online player |
| `/atc settings player <player> reset` | Reset the settings of an online player |
| `/atc toggle <player>` | Toggle it for another player |
| `/atc enable <player/@a/@r/@p>` | Turn it on for others |
| `/atc disable <player/@a/@r/@p>` | Turn it off for others |
| `/atc reload` | Reload the config |

Personal settings are `activation` (the modes above or `default`) and `sneak-messages`, `leaves` and `replant` (`default`, `on` or `off`). `default` follows the server when it changes. They are kept across logins, but anything the server turns off or a missing permission still applies.

## Permissions

| Permission | What it allows | Default |
|---|---|---|
| `autotreechop.use` | `/atc`, `/atc confirm` and `/atc usage` | Everyone |
| `autotreechop.settings` | Personal settings, also needs `autotreechop.use` | Everyone |
| `autotreechop.replant` | Replanting | Everyone |
| `autotreechop.leaves` | Leaf clearing | Everyone |
| `autotreechop.settings.other` | Settings of other online players | OP |
| `autotreechop.other` | Toggle it for others | OP |
| `autotreechop.reload` | Reload the config | OP |
| `autotreechop.updatechecker` | Update notifications | OP |
| `autotreechop.group.<name>` | Puts a player in a group | Must be granted |
| `autotreechop.vip` | Old VIP permission, deprecated, use a group instead | OP |

Outside lite mode you can manage them with a permission plugin such as [LuckPerms](https://luckperms.net/download).

## Placeholders

These need [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/).

| Placeholder | Shows |
|---|---|
| `%autotreechop_status%` | Whether it is on for the player |
| `%autotreechop_daily_uses%` | Uses today |
| `%autotreechop_daily_blocks_broken%` | Logs chopped today |

## Developer API

Through the Bukkit ServicesManager you can read a player's state, limits and cooldown and change their preference. The [API guide](docs/API.md) covers the dependency, lifecycle and threading rules, the results of each operation and a compiled example plugin.

## Translations

AutoTreeChop is translated on [Codeberg Translate](https://translate.codeberg.org/projects/autotreechop/autotreechop), new languages are welcome there.

<a href="https://translate.codeberg.org/engage/autotreechop/">
  <img src="https://translate.codeberg.org/widget/autotreechop/autotreechop/multi-auto.svg" alt="Translation status">
</a>

## Support

Ask in the [Matrix chat](https://matrix.to/#/#maoyue-dev:matrix.org) or open an [issue](https://github.com/milkteamc/AutoTreeChop/issues) for bugs. If you like the plugin, give it a ⭐ on GitHub.

## bStats

[![AutoTreeChop on bStats](https://bstats.org/signatures/bukkit/AutoTreeChop.svg)](https://bstats.org/plugin/bukkit/AutoTreeChop/20053)

The plugin sends anonymous statistics such as its version, the server software and the player count to [bStats](https://bstats.org). They help us improve it. You can turn this off in `plugins/bStats/config.yml`.

## License

Copyright (C) 2026 MilkTeaMC and contributors

AutoTreeChop is free software under the GNU General Public License, version 3 or any later version. It comes without any warranty, see [LICENSE](LICENSE) for the details.
