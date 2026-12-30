# Ambient Fireflies (UNOFFICIAL)

Find fireflies after dark in swamps and other biomes. Catch one with a glass bottle and release it later, or smelt a caught firefly into a photocyte. Combine a photocyte with a glow ink sac and brew the resulting glow powder into an awkward potion. Redstone extends the glowing effect.

Install Fabric Loader 0.16.14+, Fabric API and Java 21 on Minecraft 1.21.1. Install the mod on the client and server. LambDynamicLights is optional on the client.

Unofficial port by JustHari01 of [Ambient Fireflies by Anxietie](https://modrinth.com/mod/ambient-fireflies), based on [1.4.0 source](https://github.com/Anxietie/Fireflies/tree/eece4b08c1ab62e4655b4640a66eb1b31e2170e0). See LICENSE and NOTICE for GPL-3.0-only and changes.

Run `python prepare.py` for the pinned compile-only lighting API, then `gradle clean build` with JDK 21 and Gradle 8.14.3. The JAR does not bundle LambDynamicLights.

For a fresh isolated checkout, use `gradle -b check.gradle clean runClient` for the headless model check. For the disposable server test, review the Minecraft EULA, configure run/server.properties with server-ip=127.0.0.1 and server-port=0 and run `gradle -b server.gradle clean runServer`. Use a new test world only. Run the regular clean build again after tests.

Checks covered model baking, frog food eligibility, capture and release, persistence, luminance states, recipe registration and brewing. Live rendering, natural spawning and optional lighting integration remain untested.

AI assisted with the port, tests and documentation.
