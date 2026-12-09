package com.alexmorph.model;

import java.util.List;
import java.util.Objects;

public record MorphModel(String id, List<Bone> bones, String texturePath,
                         int textureWidth, int textureHeight) {
    public MorphModel {
        Objects.requireNonNull(id, "id");
        bones = List.copyOf(bones);
        texturePath = Objects.requireNonNullElse(texturePath, "");
        if (textureWidth < 1 || textureHeight < 1) {
            throw new IllegalArgumentException("Texture dimensions must be positive");
        }
    }
}
