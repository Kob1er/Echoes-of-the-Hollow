package com.echoes.hollow;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.item.FoodComponent;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.GameRules;
import net.minecraft.world.Heightmap;

public class EchoesMod implements ModInitializer {
    public static final String MOD_ID = "echoes";

    public static final Item HOLLOW_SHARD = register("hollow_shard", new Item(new Item.Settings()));
    public static final Item HOLLOW_BLADE = register("hollow_blade",
            new HollowBladeItem(new HollowToolMaterial(), 3, -2.4F, new Item.Settings()));

    public static final EntityType<HollowEntity> HOLLOW = Registry.register(
            Registries.ENTITY_TYPE, new Identifier(MOD_ID, "hollow"),
            FabricEntityTypeBuilder.<HollowEntity>create(SpawnGroup.MONSTER, HollowEntity::new)
                    .dimensions(EntityDimensions.fixed(0.6F, 1.95F))
                    .build());
    public static final Item HOLLOW_SPAWN_EGG = register("hollow_spawn_egg",
            new SpawnEggItem(HOLLOW, 0x120A20, 0x78F0E6, new Item.Settings()));

    public static final GameRules.Key<GameRules.BooleanRule> CORRUPTION_SPREAD =
            GameRuleRegistry.register("echoesCorruptionSpread", GameRules.Category.UPDATES,
                    GameRuleFactory.createBooleanRule(true));

    public static final Item SEVERED_MEMORY = register("severed_memory",
            new SeveredMemoryItem(new Item.Settings().maxCount(16).food(
                    new FoodComponent.Builder().hunger(0).saturationModifier(0.0F).alwaysEdible().build())));

    public static final EntityType<HollowFearEntity> HOLLOW_FEAR = Registry.register(
            Registries.ENTITY_TYPE, new Identifier(MOD_ID, "hollow_fear"),
            FabricEntityTypeBuilder.<HollowFearEntity>create(SpawnGroup.MONSTER, HollowFearEntity::new)
                    .dimensions(EntityDimensions.fixed(0.9F, 2.9F))
                    .build());
    public static final Item ECHO_RESIDUE = register("echo_residue", new Item(new Item.Settings()));
    public static final Item ECHO_PICKAXE = register("echo_pickaxe",
            new EchoPickaxeItem(new EchoToolMaterial(), 1, -2.8F, new Item.Settings()));

    private static final ArmorMaterial HOLLOWBOUND = new HollowArmorMaterial();
    public static final Item HOLLOW_HELMET = register("hollow_helmet",
            new ArmorItem(HOLLOWBOUND, ArmorItem.Type.HELMET, new Item.Settings()));
    public static final Item HOLLOW_CHESTPLATE = register("hollow_chestplate",
            new ArmorItem(HOLLOWBOUND, ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item HOLLOW_LEGGINGS = register("hollow_leggings",
            new ArmorItem(HOLLOWBOUND, ArmorItem.Type.LEGGINGS, new Item.Settings()));
    public static final Item HOLLOW_BOOTS = register("hollow_boots",
            new ArmorItem(HOLLOWBOUND, ArmorItem.Type.BOOTS, new Item.Settings()));

    public static final EntityType<HollowHungerEntity> HOLLOW_HUNGER = Registry.register(
            Registries.ENTITY_TYPE, new Identifier(MOD_ID, "hollow_hunger"),
            FabricEntityTypeBuilder.<HollowHungerEntity>create(SpawnGroup.MONSTER, HollowHungerEntity::new)
                    .dimensions(EntityDimensions.fixed(0.9F, 2.9F))
                    .build());
    public static final EntityType<NamelessEntity> NAMELESS = Registry.register(
            Registries.ENTITY_TYPE, new Identifier(MOD_ID, "nameless"),
            FabricEntityTypeBuilder.<NamelessEntity>create(SpawnGroup.MONSTER, NamelessEntity::new)
                    .dimensions(EntityDimensions.fixed(0.9F, 2.9F))
                    .build());
    public static final Item FEAR_CORE = register("fear_core", new Item(new Item.Settings()));
    public static final Item HUNGER_CORE = register("hunger_core", new Item(new Item.Settings()));
    public static final Item NAME_CORE = register("name_core", new Item(new Item.Settings()));
    public static final Item GREAT_SEAL = register("great_seal", new Item(new Item.Settings()));
    public static final Item HOLLOW_HEART = register("hollow_heart", new Item(new Item.Settings()));

    public static final Item VEIL_DAGGER = register("veil_dagger",
            new VeilDaggerItem(new HollowToolMaterial(), 1, -1.6F, new Item.Settings()));
    public static final Item OBLIVION_PICKAXE = register("oblivion_pickaxe",
            new EchoPickaxeItem(new OblivionToolMaterial(), 1, -2.8F, new Item.Settings()));

    public static final Item CORRUPTION_SEED = register("corruption_seed",
            new CorruptionSeedItem(new Item.Settings()));

    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(MOD_ID, name), item);
    }

    @Override
    public void onInitialize() {
        EchoesSounds.init();
        EchoesBlocks.init();
        EchoesContent.init();
        Abilities.init();

        // Своя вкладка в творческом режиме для всего, что есть в моде
        Registry.register(Registries.ITEM_GROUP, new Identifier(MOD_ID, "main"), FabricItemGroup.builder()
                .icon(() -> new ItemStack(HOLLOW_BLADE))
                .displayName(Text.translatable("itemGroup.echoes.main"))
                .entries((context, entries) -> Registries.ITEM.stream()
                        .filter(item -> Registries.ITEM.getId(item).getNamespace().equals(MOD_ID))
                        .forEach(item -> entries.add(item)))
                .build());



        FabricDefaultAttributeRegistry.register(HOLLOW, HollowEntity.createHollowAttributes());
        SpawnRestriction.register(HOLLOW, SpawnRestriction.Location.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.MONSTER, HOLLOW, 40, 1, 2);


        FabricDefaultAttributeRegistry.register(HOLLOW_FEAR, HollowFearEntity.createBossAttributes());
        FabricDefaultAttributeRegistry.register(HOLLOW_HUNGER, HollowHungerEntity.createBossAttributes());
        FabricDefaultAttributeRegistry.register(NAMELESS, NamelessEntity.createBossAttributes());

        ServerTickEvents.END_SERVER_TICK.register(Hollowness::tick);

        // После смерти Пустотность обнуляется
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            if (!alive) {
                HollownessState.get(newPlayer.getServer()).set(newPlayer.getUuid(), 0);
            }
        });
    }
}
