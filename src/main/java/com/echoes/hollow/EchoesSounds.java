package com.echoes.hollow;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public final class EchoesSounds {
    public static final SoundEvent HOLLOW_AMBIENT = register("hollow_ambient");
    public static final SoundEvent HOLLOW_HURT = register("hollow_hurt");
    public static final SoundEvent HOLLOW_DEATH = register("hollow_death");
    public static final SoundEvent RITUAL = register("ritual");
    public static final SoundEvent HEARTBEAT = register("heartbeat");

    private static SoundEvent register(String name) {
        Identifier id = new Identifier(EchoesMod.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void init() {
    }
}
