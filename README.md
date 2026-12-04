# WVRN Utilities

A collection of small server-side utilities for Fabric.

## `//that` command

Extension to WorldEdit that allows you to select the build you are looking at. It selects it until the box is surrounded by air blocks only.

Requires WorldEdit; without it the command is not registered and the rest of the mod works as usual.

In `config/wvrn-utilities.json` config you can change maximum selection area.

## No container drops

When a player breaks a container (chest, barrel, furnace, hopper, ...), its items are deleted instead of spilled on the ground. Shulker boxes are not affected: they keep their items inside the dropped box. Explosions and other non-player breaks still spill items as usual.

Turn it off with `"disableContainerDrops": false` in `config/wvrn-utilities.json`.

## TODO

- Display worldedit selection on scoreboard on the left
- //rs aliases