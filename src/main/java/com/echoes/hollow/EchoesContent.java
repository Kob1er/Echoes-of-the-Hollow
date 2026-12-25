package com.echoes.hollow;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.PillarBlock;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;

/** Всё, что добавлено в 1.1.0. */
public final class EchoesContent {
    public static final EntityType<CrawlerEntity> CRAWLER = entity("crawler", CrawlerEntity::new, 0.9F, 0.7F);
    public static final EntityType<WhispererEntity> WHISPERER = entity("whisperer", WhispererEntity::new, 0.6F, 1.95F);
    public static final EntityType<LightEaterEntity> LIGHT_EATER = entity("light_eater", LightEaterEntity::new, 0.6F, 1.95F);
    public static final EntityType<FacelessEntity> FACELESS = entity("faceless", FacelessEntity::new, 0.9F, 2.9F);

    public static final Block HOLLOW_LOG = block("hollow_log", new PillarBlock(
            AbstractBlock.Settings.create().strength(2.0F).sounds(BlockSoundGroup.WOOD)));
    public static final Block HOLLOW_PLANKS = block("hollow_planks", new Block(
            AbstractBlock.Settings.create().strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD)));
    public static final Block MEMORY_LANTERN = block("memory_lantern", new MemoryLanternBlock(
            AbstractBlock.Settings.create().strength(1.0F).sounds(BlockSoundGroup.GLASS).luminance(state -> 15)));
    public static final Block ANCIENT_STONE = block("ancient_stone", new Block(
            AbstractBlock.Settings.create().strength(2.0F, 8.0F).sounds(BlockSoundGroup.DEEPSLATE)));

    public static final Item FACE_CORE = item("face_core", new Item(new Item.Settings()));
    public static final Item FACELESS_MASK = item("faceless_mask",
            new ArmorItem(new HollowArmorMaterial(), ArmorItem.Type.HELMET, new Item.Settings()));

    private static <T extends HollowEntity> EntityType<T> entity(
            String name, EntityType.EntityFactory<T> factory, float width, float height) {
        return Registry.register(Registries.ENTITY_TYPE, new Identifier(EchoesMod.MOD_ID, name),
                FabricEntityTypeBuilder.<T>create(SpawnGroup.MONSTER, factory)
                        .dimensions(EntityDimensions.fixed(width, height))
                        .build());
    }

    private static Item item(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(EchoesMod.MOD_ID, name), item);
    }

    private static Block block(String name, Block block) {
        Registry.register(Registries.BLOCK, new Identifier(EchoesMod.MOD_ID, name), block);
        item(name, new BlockItem(block, new Item.Settings()));
        return block;
    }

    private static <T extends HollowEntity> void naturalMob(EntityType<T> type, String name, int weight, int color) {
        FabricDefaultAttributeRegistry.register(type, HollowEntity.createHollowAttributes());
        SpawnRestriction.register(type, SpawnRestriction.Location.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, type, weight, 1, 1);
        item(name + "_spawn_egg", new SpawnEggItem(type, 0x120A20, color, new Item.Settings()));
    }

    public static void init() {
        naturalMob(CRAWLER, "crawler", 20, 0x8A5CC0);
        naturalMob(WHISPERER, "whisperer", 10, 0xC8C8D8);
        naturalMob(LIGHT_EATER, "light_eater", 10, 0xF0C850);
        FabricDefaultAttributeRegistry.register(FACELESS, FacelessEntity.createBossAttributes());

        Identifier ruins = new Identifier(EchoesMod.MOD_ID, "ruins");
        Registry.register(Registries.FEATURE, ruins, new RuinsFeature(DefaultFeatureConfig.CODEC));
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.SURFACE_STRUCTURES,
                RegistryKey.of(RegistryKeys.PLACED_FEATURE, ruins));
    }
}
