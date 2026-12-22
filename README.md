# CorpseReborn
This is a port of the plugin Corpses by Virizion (https://www.spigotmc.org/resources/corpses.1817/) that myself and others have ported to Spigot 1.7.10-1.16.4

This fork only builds for CraftBukkit/Spigot **1.8.8 (`v1_8_R3`)** and **1.12.x (`v1_12_R1`, compiled against 1.12.2)**. Both adapters are included in the same plugin JAR.

## Build

Use Spigot BuildTools with Java 8 to install the full server dependencies in your local Maven repository (the API-only JARs do not contain NMS):

```sh
java -jar BuildTools.jar --rev 1.8.8
java -jar BuildTools.jar --rev 1.12.2
```

Switch to **JDK 25** to run Gradle and compile against the legacy Spigot classes. Use `./gradlew clean build` (Windows: `gradlew.bat clean build`). The output is `build/libs/CorpseReborn.jar` and targets Java 8.

Link to my plugin: https://www.spigotmc.org/resources/corpsereborn.29875/

Premade addons that I have made for people: https://github.com/egold555/CorpseReborn-Add-ons

Stats page: http://web2.golde.org/files/spigot/CorpseReborn/stats/

*Credit to Virizion for making the original 1.8 - 1.8.8 plugin. All I did was add and modify his code. Without his amazing work this would not have been possable!*
