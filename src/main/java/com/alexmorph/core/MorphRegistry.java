package com.alexmorph.core;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class MorphRegistry {
    private static final Map<String, MorphProfile> PROFILES = new ConcurrentHashMap<>();
    private MorphRegistry() {}

    public static void registerBuiltIns() {
        register(new MorphProfile("alexmorph:default", "Default Player",
                "alexmorph:humanoid", "", "default", "none"));
    }

    public static void register(MorphProfile profile) {
        if (PROFILES.putIfAbsent(profile.id(), profile) != null) {
            throw new IllegalStateException("Duplicate morph id: " + profile.id());
        }
    }

    public static Optional<MorphProfile> get(String id) {
        return Optional.ofNullable(PROFILES.get(id));
    }

    public static Collection<MorphProfile> all() {
        return List.copyOf(PROFILES.values());
    }
}
