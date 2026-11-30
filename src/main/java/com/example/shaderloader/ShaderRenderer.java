package com.example.shaderloader;

import java.nio.file.Path;

/**
 * HOOK POINT. This is where actual shader rendering would go.
 *
 * A real Iris-style implementation needs to:
 *  1. Read shaders/*.vsh / *.fsh (and shaders.properties) from the pack folder or zip.
 *  2. Preprocess GLSL (#include, #define, #ifdef, option macros).
 *  3. Compile programs: gbuffers_*, shadow, composite*, final.
 *  4. Create framebuffers/colortex targets and bind uniforms (sunPosition, cameraPosition, ...).
 *  5. Redirect terrain/entity/etc. rendering into the gbuffers via mixins, then run composite passes.
 *
 * This scaffold only tracks which pack is selected.
 */
public final class ShaderRenderer {
    private ShaderRenderer() {}

    public static void onPackChanged(Path packPath) {
        if (packPath == null) {
            ShaderLoaderClient.LOGGER.info("Shaders disabled");
            return;
        }
        ShaderLoaderClient.LOGGER.info("Selected shader pack: {}", packPath);
        // TODO: load and compile the pack here.
    }
}
