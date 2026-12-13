# Stardust port — Meteor 26.3 / MC 26.3

Status: **build-config port only**. Deep API fixes not yet attempted.

## Done
- gradle.properties: MC 26.3, Meteor 26.3-SNAPSHOT, fabric-loader 0.19.5, yarn n/a (MC 26.3 uses official mappings), Xaero versions updated, JDK 25 (per Meteor).
- build.gradle: fabric-loom 1.18-SNAPSHOT.
- gradle-wrapper: 9.8.0.
- Removed javax.annotation.Nullable (52 files).
- fabric.mod.json uses ${mc_version}.

## Not done (heavy — MC 26.3 is a major version jump)
- All mixin targets, Meteor module APIs, DrawContext, HoverEvent/ClickEvent, accessors need rewriting against MC 26.3 + Meteor 26.3.
- Xaero integration needs new API.
- In-game testing required.

## Marked (MNW)
- Effectively everything beyond build config. This branch is a scaffold; expect to fix compile errors before it builds.

## Note
MC 26.3 is a major Minecraft version jump. Many Stardust features will be (MNW) until individually ported and tested.
