# olivieTort

Client-side Fabric practice HUD for Minecraft Java Edition **26.4**.

## Current features
- On-screen FPS counter
- Player XYZ coordinates
- Small, lightweight client HUD

This is a visual/training utility. It does not automate aiming, attacking, or interacting with other players.

## Build
Requires Java 25 and Gradle 9.8.

```bash
gradle clean build
```

The installable mod JAR is created in `build/libs/`.

## GitHub Actions
Every push or pull request to `main`, plus manual workflow dispatch, runs the Gradle build and uploads the JAR as an Actions artifact.

## Toolchain
Uses Fabric Loader 0.20.1, Fabric API 0.169.4+26.4, Fabric Loom 1.19, Gradle 9.8, and Minecraft's official unobfuscated names for 26.4. No Yarn/intermediary mappings or hand-written offsets are used.
