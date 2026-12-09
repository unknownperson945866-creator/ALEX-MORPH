package com.alexmorph.core;

import java.util.Objects;

public record MorphProfile(String id, String displayName, String modelId,
                           String textureId, String animationSetId, String abilitySetId) {
    public MorphProfile {
        id = requireId(id);
        displayName = Objects.requireNonNull(displayName, "displayName");
        modelId = requireId(modelId);
        textureId = Objects.requireNonNullElse(textureId, "");
        animationSetId = Objects.requireNonNullElse(animationSetId, "default");
        abilitySetId = Objects.requireNonNullElse(abilitySetId, "none");
    }

    private static String requireId(String value) {
        Objects.requireNonNull(value, "id");
        if (!value.matches("[a-z0-9_.-]+:[a-z0-9_./-]+")) {
            throw new IllegalArgumentException("Invalid namespaced id: " + value);
        }
        return value;
    }
}
