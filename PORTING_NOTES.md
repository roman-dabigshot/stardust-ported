# Stardust port — 1.21.11 (Meteor 1.21.11-SNAPSHOT)

Status: **partial port**. Build config updated; deep Meteor/MC API fixes remain.

## Done
- gradle.properties: MC 1.21.11, yarn +build.6, loader 0.18.2, Meteor 1.21.11-SNAPSHOT, Xaero versions updated.
- build.gradle: fabric-loom 1.17-SNAPSHOT (Gradle 9.7.1 compatible).
- Removed `javax.annotation.Nullable` (unavailable on JDK 21 / newer MC). 52 files patched; `@Nullable` annotations dropped (informational only).
- fabric.mod.json uses `${mc_version}` (auto).

## Remaining compile errors (categorized)
1. `cannot find symbol` (68) — Meteor classes/methods renamed or removed between 1.21.4 and 1.21.11. Affected: meteor mixins (AirPlace, AutoLog, AutoMend, ...), module classes, accessors.
2. `main has private access` (9) — MC internals that became private (MinecraftClient.main, etc.).
3. `selectedSlot has private access` (6) — PlayerInventory.selectedSlot.
4. `HoverEvent is abstract` / `ClickEvent is abstract` (6) — MC 1.21 changed these to abstract; need factory methods.
5. `Style` cannot be cast to `StyleAccessor` (4) — accessor mixin targets changed.
6. `DrawContext cannot be converted to int` (1, xaero mixin) — DrawContext API change.
7. `cameraEntity`, `connect`, `ProfileComponent`, `method ...` (misc) — MC/Meteor API drift.

## Features likely (MNW) — may not work
- Meteor mixin hooks into renamed/removed Meteor classes (AirPlace, AutoLog, AutoMend, BetterTooltips, ExpThrower, Freecam, ItemPhysics, Nametags, NoRender, Notifier, OnlinePlayers, PacketCanceller, PeekScreen, WHeader/WWindow).
- Meteor GUI theme overrides (GuiTheme, MeteorGuiTheme, ModuleScreen, ModulesScreen).
- Xaero minimap/worldmap mixin (DrawContext change).
- 2b2t-specific commands (FirstSeen/LastSeen/Playtime/Stats) — depend on 2b2t API stability.
- AutoMason / AutoSmith / Grinder — inventory syncId/revision API changes.
- SignHistorian, ChatSigns — sign rendering API changes.
- HoverEvent/ClickEvent-based features (chat links, tooltips).

## Next steps to finish
- For each `cannot find symbol`, look up the new name in Meteor 1.21.11 sources jar and update call sites.
- Replace private-field access with accessor mixins or reflection.
- Update HoverEvent/ClickEvent to use factory methods (HoverEvent.Action.SHOW_TEXT etc.).
- In-game test each module; mark remaining (MNW).

## Note
This port was done mechanically without in-game testing. Verify before publishing to Modrinth/CurseForge.
