# Jomaxx Essentials — Fabric 1.21.11

This is an initial source project, not a finished/verified JAR.

## Requirements
- JDK 21
- Gradle (or add the Gradle wrapper from the Fabric template)
- Minecraft Java 1.21.11

## Build
Run `gradle build` in this folder. The output JAR should be in `build/libs/`.

## Open the menu
Press **Right Shift** in-game.

## Current implementation status
- Custom Jomaxx Essentials menu shell and page navigation.
- Toggles and numeric +/- controls for the listed options.
- Settings are saved to `.minecraft/config/jomaxx-essentials.json`.
- The supplied screenshot-inspired colors and layout are approximated in code.

Important: This starter does **not yet implement** the deeper game hooks for protected inventory actions, dropped-item rendering modes/scales, kill/mace particle effects, or the totem pop renderer. Those require version-specific rendering/input mixins and in-game testing. The controls for these options currently store their values only. Do not treat this as the completed feature-equivalent mod yet.
