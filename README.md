# SpawnerFinder — fixed build source
Target: Minecraft 1.21.1, NeoForge 21.1.268, Java 21.
Client-side scanner for vanilla spawner blocks in chunks already loaded by the client. Orange outline through walls. Toggle with O. It does not force-load chunks and works independently of Tectonic's terrain layout.

## Update your GitHub repository
Replace the old project files with all files in this ZIP, including the hidden `.github` folder. Commit and push to `main`. GitHub Actions should start a new build. If successful, download the artifact from the Actions run and extract the JAR.

This is source code, not a precompiled JAR. The change in this revision fixes the compiler error by using `net.neoforged.neoforge.client.event.ClientTickEvent`, which is the NeoForge 1.21.1 client tick event package.
