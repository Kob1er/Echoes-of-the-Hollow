package com.echoes.hollow;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.PersistentState;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Map;
import java.util.UUID;

/** Хранит Пустотность игроков вместе с миром. */
public class HollownessState extends PersistentState {
    private final Map<UUID, Integer> values = new HashMap<>();

    public static final int NONE = 0;
    public static final int LIGHT = 1;
    public static final int DARK = 2;
    private final Map<UUID, Integer> paths = new HashMap<>();

    public int getPath(UUID id) {
        return paths.getOrDefault(id, NONE);
    }

    public void setPath(UUID id, int path) {
        paths.put(id, path);
        markDirty();
    }

    private final Set<UUID> forgotten = new HashSet<>();

    public boolean hasForgotten(UUID id) {
        return forgotten.contains(id);
    }

    public void setForgotten(UUID id, boolean value) {
        if (value) forgotten.add(id);
        else forgotten.remove(id);
        markDirty();
    }

    public static HollownessState get(MinecraftServer server) {
        return server.getOverworld().getPersistentStateManager()
                .getOrCreate(HollownessState::fromNbt, HollownessState::new, "echoes_hollowness");
    }

    private static HollownessState fromNbt(NbtCompound nbt) {
        HollownessState state = new HollownessState();
        for (String key : nbt.getKeys()) {
            if (key.startsWith("forgot_")) {
                state.forgotten.add(UUID.fromString(key.substring(7)));
            } else if (key.startsWith("path_")) {
                state.paths.put(UUID.fromString(key.substring(5)), nbt.getInt(key));
            } else {
                state.values.put(UUID.fromString(key), nbt.getInt(key));
            }
        }
        return state;
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt) {
        values.forEach((id, value) -> nbt.putInt(id.toString(), value));
        paths.forEach((id, path) -> nbt.putInt("path_" + id, path));
        forgotten.forEach(id -> nbt.putBoolean("forgot_" + id, true));
        return nbt;
    }

    public int get(UUID id) {
        return values.getOrDefault(id, 0);
    }

    public void set(UUID id, int value) {
        values.put(id, Math.max(0, Math.min(100, value)));
        markDirty();
    }

    public void add(UUID id, int amount) {
        set(id, get(id) + amount);
    }
}
