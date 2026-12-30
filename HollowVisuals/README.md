# HollowVisuals

Client-side Fabric mod project for Minecraft 1.21.11.

## Build
1. Install JDK 21.
2. Open this folder in VS Code.
3. Run `.\gradlew build` in the integrated terminal.
4. The mod JAR will be in `build/libs/`.

## Current prototype
- Red/black category-based configuration screen.
- Right Shift opens the menu (can be rebound in Minecraft Controls).
- JSON configuration saved to `.minecraft/config/hollowvisuals.json`.
- Landing-wave settings UI (size, opacity, duration).

## Development status
This is the first project scaffold. Skybox rendering, kill/hit particles, and the actual landing-wave renderer are not implemented yet. They are planned for the next implementation pass.
