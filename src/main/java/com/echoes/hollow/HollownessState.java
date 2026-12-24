package com.echoes.hollow;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.PersistentState;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** Хранит Пустотность игроков вместе с миром. */
public class HollownessState extends PersistentState {
    private final Map<UUID, Integer> values = new HashMap<>();

    public static HollownessState get(MinecraftServer server) {
        return server.getOverworld().getPersistentStateManager()
                .getOrCreate(HollownessState::fromNbt, HollownessState::new, "echoes_hollowness");
    }

    private static HollownessState fromNbt(NbtCompound nbt) {
        HollownessState state = new HollownessState();
        for (String key : nbt.getKeys()) {
            state.values.put(UUID.fromString(key), nbt.getInt(key));
        }
        return state;
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt) {
        values.forEach((id, value) -> nbt.putInt(id.toString(), value));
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
