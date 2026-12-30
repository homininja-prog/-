package com.custom.hardcoreprogression;

import com.mojang.serialization.Codec;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(HardcoreProgressionMod.MODID)
public class HardcoreProgressionMod {
    public static final String MODID = "hardcoreprogression";

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOT_MODIFIER_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MODID);

    public static final RegistryObject<Item> RAW_IRON_SHARD = ITEMS.register("raw_iron_shard",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_GOLD_SHARD = ITEMS.register("raw_gold_shard",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_COPPER_SHARD = ITEMS.register("raw_copper_shard",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_DIAMOND_SHARD = ITEMS.register("raw_diamond_shard",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> IRON_SHARD = ITEMS.register("iron_shard",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GOLD_SHARD = ITEMS.register("gold_shard",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> COPPER_SHARD = ITEMS.register("copper_shard",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DIAMOND_SHARD = ITEMS.register("diamond_shard",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> COPPER_NUGGET = ITEMS.register("copper_nugget",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DIAMOND_NUGGET = ITEMS.register("diamond_nugget",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ELYTRA_WING = ITEMS.register("elytra_wing",
            () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON)));

    public static final RegistryObject<Codec<? extends IGlobalLootModifier>> REPLACE_ORE_DROPS =
            LOOT_MODIFIER_SERIALIZERS.register("replace_ore_drops", ReplaceOreDropsModifier.CODEC);

    public HardcoreProgressionMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(modEventBus);
        LOOT_MODIFIER_SERIALIZERS.register(modEventBus);
        modEventBus.addListener(this::addCreative);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(RAW_IRON_SHARD);
            event.accept(IRON_SHARD);
            event.accept(RAW_GOLD_SHARD);
            event.accept(GOLD_SHARD);
            event.accept(RAW_COPPER_SHARD);
            event.accept(COPPER_SHARD);
            event.accept(COPPER_NUGGET);
            event.accept(RAW_DIAMOND_SHARD);
            event.accept(DIAMOND_SHARD);
            event.accept(DIAMOND_NUGGET);
            event.accept(ELYTRA_WING);
        } else if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ELYTRA_WING);
        }
    }

    @SubscribeEvent
    public void onEntityJoinLevel(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        if (event.getLevel().dimension() == Level.END && event.getEntity() instanceof ItemFrame frame) {
            ItemStack current = frame.getItem();
            if (!current.isEmpty() && current.is(Items.ELYTRA)) {
                frame.setItem(new ItemStack(ELYTRA_WING.get()), false);
            }
        }
    }
}
