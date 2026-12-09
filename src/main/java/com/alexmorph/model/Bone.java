package com.alexmorph.model;

import java.util.List;
import java.util.Objects;

public record Bone(String name, String parent, Vec3 pivot, Vec3 rotation, List<ModelCube> cubes) {
    public Bone {
        Objects.requireNonNull(name, "name");
        parent = Objects.requireNonNullElse(parent, "");
        pivot = Objects.requireNonNullElse(pivot, Vec3.ZERO);
        rotation = Objects.requireNonNullElse(rotation, Vec3.ZERO);
        cubes = List.copyOf(cubes);
    }
}
