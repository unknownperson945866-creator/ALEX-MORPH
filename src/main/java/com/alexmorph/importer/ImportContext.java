package com.alexmorph.importer;

import java.nio.file.Path;
import java.util.Objects;

public record ImportContext(Path assetRoot, long maxInputBytes, int maxBones, int maxCubes) {
    public ImportContext {
        Objects.requireNonNull(assetRoot, "assetRoot");
        if (maxInputBytes < 1 || maxBones < 1 || maxCubes < 1) {
            throw new IllegalArgumentException("Import limits must be positive");
        }
    }

    public static ImportContext safeDefaults(Path root) {
        return new ImportContext(root, 16L * 1024 * 1024, 512, 8192);
    }
}
