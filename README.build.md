Building SpawnP (Paper 1.21.11) and installing plugin

Build (Maven):

1. Ensure Java 17 and Maven are installed.
2. From repository root run:

   mvn -DskipTests package

Artifacts produced:
- target/spawnp-1.0.0.jar         // normal JAR (server provides Paper API)
- target/spawnp-1.0.0-all.jar     // shaded JAR (includes dependencies except server API)

Install on server:
1. Copy the desired JAR (spawnp-1.0.0-all.jar or spawnp-1.0.0.jar) into the server's plugins/ directory.
2. Start or restart the server. Verify the plugin loaded in console or with /pl.

Notes:
- Recommended: use provided artifact (spawnp-1.0.0.jar) to avoid shading server API.
- For Folia compatibility avoid long blocking tasks on the main thread; this plugin performs only lightweight checks and teleports.
