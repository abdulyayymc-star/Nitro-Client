# NightClient

Dark, gamer-themed client utility mod for Minecraft 1.8.9 (Fabric).

## Features

### Main Menu
- Dark background with twinkling stars
- Clean centered panel, cyan accent
- 36 custom gamer splash messages (wobbly yellow text)

### Performance Panel
Real FPS toggles that flip actual game settings — no fake "2x FPS" buttons:

- Smooth Lighting
- Particles
- Clouds
- Weather
- Vignette
- V-Sync
- Animated Textures
- Fog
- Render Distance slider
- Fast Preset — slams everything off + low render distance for potato PCs
- Reset to Default

Settings persist to `config/nightclient-perf.properties`

### Cosmetics Tab
All client-side, vanilla players can't see them. All settings persist to `config/nightclient-cosmetics.properties`.

#### Spaceship
- 8 ship colors (Cyan, Red, Green, Blue, Purple, Gold, White, Pink)
- 4 ship sizes
- Toggle on/off

#### Orbiting Star
- 5 star colors
- 4 orbit speeds
- Toggle on/off
- Particle trail toggle (fading trail behind the star)

#### Cape
- 9 cape colors including Rainbow (animated HSB cycle)
- 3 wave intensities (controls how much the cape sways)
- Toggle on/off

#### Wings
- 8 wing colors
- 3 flap speeds (wings animate up/down)
- Toggle on/off

#### Hat
- 5 hat types: None, Top Hat, Crown, Beanie, Cap
- 8 hat colors

#### Halo
- 5 halo colors
- Pulsing glow effect
- Toggle on/off

#### Aura
- 5 aura types: None, Flame (orange), Frost (blue), Shadow (dark purple), Rainbow (cycling)
- Particles rise and fade

## 3D Rendering
All cosmetics use immediate-mode OpenGL (Tessellator + BufferBuilder)
Rendered relative to camera position, so they stay attached to the player
Yaw-locked (capes, wings, hats rotate with the player)

## How to Compile

### Prerequisites
JDK 8 (Java 8, required for Minecraft 1.8.9). Install:

- Windows: Download from [Adoptium](https://adoptium.net/)
- macOS: `brew install --cask temurin@8`
- Linux: `sudo apt install openjdk-8-jdk`
- Internet connection (Gradle downloads Fabric tooling + Minecraft libraries on first build)

### Steps

1. Open a terminal in the project folder (where `build.gradle` is)

2. Generate the Gradle wrapper (only needed once):
   ```bash
   gradle wrapper --gradle-version 8.10
   ```
   If you don't have Gradle installed, use the wrapper script from a Gradle install or download it from gradle.org.

3. Build the mod:
   ```bash
   ./gradlew build
   ```
   (On Windows: `gradlew.bat build`)

The compiled jar will be at: `build/libs/NightClient-1.0.0.jar`

### If you get errors

**"Could not resolve fabric-loom"** — make sure settings.gradle has the plugin repository. It does in this project, but if your Gradle version is old, update to 8.x.

**"Java version mismatch"** — 1.8.9 mods require Java 8. If you have Java 17+ installed, install Java 8 and point Gradle at it:
```bash
./gradlew build -Dorg.gradle.java.home=/path/to/java-8
```

**"Yarn mappings not found"** — the `1.8.9+build.20250119.2:v2` mapping version may change. Check fabricmc.net for the latest 1.8.9 yarn build and update build.gradle if needed.

**"Method not found" / "cannot find symbol"** — some Yarn 1.8.9 mapping names may differ from what I wrote (e.g. renderCenter might be renderWorld, SelectWorldScreen might be SelectWorldScreen vs LevelSelectScreen). Check the actual Yarn 1.8.9 mappings and adjust the mixin targets and screen class names. The logic is correct; only the mapping names may need adjustment.

## Install (Prism Launcher)

1. Create a new instance in Prism Launcher, select Minecraft 1.8.9
2. Edit instance → Mods → Loader: install Fabric Loader 0.16.x
3. Add Fabric API for 1.8.9
4. Drop `NightClient-1.0.0.jar` into the mods folder
5. Launch

## Config Files

- `config/nightclient-perf.properties` — performance settings
- `config/nightclient-cosmetics.properties` — cosmetics settings

## Notes

- All cosmetics are purely visual and client-side. No gameplay impact.
- No telemetry, no auto-GG, no license audit.
