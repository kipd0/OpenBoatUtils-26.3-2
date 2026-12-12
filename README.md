> <img src="https://github.com/o7Moon/OpenBoatUtils/blob/main/src/main/resources/assets/openboatutils/OpenBoatUtils.png?raw=true" width = 300>


# OpenBoatUtils
OpenBoatUtils is a client mod that gives server plugins an interface to modify boat physics. If you want to play with modified physics, you can join servers that support OpenBoatUtils (like `frosthex.com` and `mc.boatlabs.net`, where certain tracks have modified physics), or you can test the mod with commands in singleplayer.

## Minecraft 26.2

Sign in to GitHub and open the [latest successful 26.2 build](https://github.com/kipd0/OpenBoatUtils-26.3-2/actions?query=branch%3A26.2+status%3Asuccess+workflow%3A%22Build+OpenBoatUtils%22). Download the OpenBoatUtils JAR under **Artifacts** and put it in your Minecraft `mods` folder.

Install the mod on the client with Java 25, Fabric Loader 0.20.1 or newer, and Fabric API for Minecraft 26.2. The mod includes commands for the integrated singleplayer server.

Run `./gradlew build` with JDK 25 to compile the mod and run the compatibility tests. The installable JAR is in `build/libs` alongside a separate sources JAR.

Run `./gradlew runClientGameTest` with a graphical display to start Minecraft and test boat movement, scaling, and reset in a temporary singleplayer world.

## Feature showcase:

(click the thumbnail to open youtube, github wont embed)

[![youtube video embed](https://img.youtube.com/vi/w-TCB9UFH4s/0.jpg)](https://www.youtube.com/watch?v=w-TCB9UFH4s)

There is more information about the features and how they work on the [wiki](https://github.com/o7Moon/OpenBoatUtils/wiki).

For plugin developers, the wiki also includes [documentation for the packet api](https://github.com/o7Moon/OpenBoatUtils/wiki/Packets).

---
# Credits:
- BoatHub, for creating the original BoatUtils
- Pigalala, for help with porting to 1.21
- Kikugie, for maintaining [stonecutter](https://stonecutter.kikugie.dev/)

> [!IMPORTANT]
> Requires [Fabric API](https://modrinth.com/mod/fabric-api).
