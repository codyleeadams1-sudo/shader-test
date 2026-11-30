# Shader Loader (Fabric, Minecraft 1.21.11)

Scaffold for an Iris-style shader loader.

## What works
- Creates `.minecraft/shaderpacks/` on startup
- Detects packs (folders containing `shaders/`, and `.zip` files)
- Press **K** in game to pick a pack; selection is saved to `config/shaderloader.txt`

## What does NOT work yet
Actual rendering. `ShaderRenderer.java` is the hook where GLSL loading, gbuffers,
composite passes and uniforms would be implemented (needs mixins into the renderer).

## Build
- GitHub: push this repo, the Actions workflow builds the jar (see the artifact `shaderloader-jar`).
- Locally: install Gradle 9.2+ and JDK 21, run `gradle wrapper` once, then `./gradlew build`.
  The jar lands in `build/libs/`.

Not compiled or tested by the author of this scaffold; version numbers in
`gradle.properties` may need adjusting.
