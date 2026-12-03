# Infinity Stones

A Minecraft Java Edition mod for **Forge 1.20.1**, adding six collectible Infinity Stones, an Infinity Gauntlet, and a Reality Sword.

## Features

- **Time Stone:** applies a temporary slowing effect to other online players, with a cooldown.
- **Space Stone:** opens a teleport interface backed by client-server networking.
- **Reality Stone:** grants a temporary strength effect and an enchanted Reality Sword.
- **Power Stone:** applies Wither while carried in the player's inventory.
- **Mind Stone:** prevents mobs from selecting its holder as a new target.
- **Soul Stone:** provides a death-prevention effect with a cooldown.
- **Infinity Gauntlet:** adds held-item combat and health modifiers, regeneration, and a snap ability that removes half of the eligible loaded living entities.
- **Stone acquisition:** boss drops and chest loot modifiers, with a persistent world record tracking stones that have already been awarded.
- **Administration:** permission-protected commands for inspecting and resetting the stone drop record.
- English and German item translations, custom textures, item models, a crafting recipe, and an advancement.

Ability durations, cooldowns, drop probabilities, and related options are defined in `StoneConfig.java`.

## Requirements

- Minecraft Java Edition **1.20.1**
- Minecraft Forge **47.4.29**, the development version configured in this project
- **Java 17** for the mod's target runtime
- **JDK 21** to run the included Gradle wrapper; Gradle selects a Java 17 toolchain for compilation

## Build from source

On Windows, set `JAVA_HOME` to your JDK 21 installation and run:

```powershell
.\gradlew.bat build renameJar
```

On macOS or Linux:

```sh
chmod +x gradlew
./gradlew build renameJar
```

The remapped mod JAR is written to `build/libs/`. Use the JAR **without** the `-unobfuscated` suffix for a normal Forge installation. The unobfuscated JAR is a development artifact.

If Gradle does not detect an existing JDK 17, pass its installation directory explicitly:

```powershell
.\gradlew.bat '-Porg.gradle.java.installations.paths=C:\path\to\jdk-17' build renameJar
```

Install the remapped JAR in the `mods` folder of a matching Forge profile. Back up a world before trying gameplay-changing abilities such as the gauntlet's snap.

## Development

```powershell
.\gradlew.bat runClient
.\gradlew.bat runServer
```

The dedicated server run is configured with `--nogui`. Local run folders, worlds, build outputs, and Gradle caches are excluded from version control.

### Administrator commands

```text
/infinitystones status
/infinitystones reset
```

These commands require permission level 2. Reset clears the stored acquisition record, allowing tracked stones to be awarded again.

## Source layout

```text
src/main/java/com/prospira/infinitystones/   Mod logic, abilities, networking, and saved data
src/main/resources/assets/infinitystones/   Item models, textures, and translations
src/main/resources/data/                    Recipes, loot modifiers, and advancement data
```

## Attribution and licensing

The mod metadata currently declares **All Rights Reserved**. The existing Forge MDK license and attribution files are retained as supplied. Publishing this source repository does not change those terms or the rights held by the respective asset and trademark owners.
