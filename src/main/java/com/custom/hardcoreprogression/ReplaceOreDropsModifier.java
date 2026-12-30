package com.custom.hardcoreprogression;

import com.google.common.base.Suppliers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class ReplaceOreDropsModifier extends LootModifier {
    public static final Supplier<Codec<ReplaceOreDropsModifier>> CODEC = Suppliers.memoize(() ->
            RecordCodecBuilder.create(inst -> codecStart(inst).apply(inst, ReplaceOreDropsModifier::new))
    );

    public ReplaceOreDropsModifier(LootItemCondition[] conditionsIn) {
        super(conditionsIn);
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if (state == null || !state.is(Tags.Blocks.ORES)) {
            return generatedLoot;
        }

        ObjectArrayList<ItemStack> modifiedLoot = new ObjectArrayList<>();
        for (ItemStack stack : generatedLoot) {
            Item item = stack.getItem();
            if (item == Items.RAW_IRON) {
                int count = stack.getCount() * (2 + context.getRandom().nextInt(3));
                modifiedLoot.add(new ItemStack(HardcoreProgressionMod.RAW_IRON_SHARD.get(), count));
            } else if (item == Items.RAW_GOLD) {
                int count = stack.getCount() * (2 + context.getRandom().nextInt(3));
                modifiedLoot.add(new ItemStack(HardcoreProgressionMod.RAW_GOLD_SHARD.get(), count));
            } else if (item == Items.RAW_COPPER) {
                int count = stack.getCount() * (1 + context.getRandom().nextInt(2));
                modifiedLoot.add(new ItemStack(HardcoreProgressionMod.RAW_COPPER_SHARD.get(), count));
            } else if (item == Items.DIAMOND) {
                int count = stack.getCount() * (2 + context.getRandom().nextInt(3));
                modifiedLoot.add(new ItemStack(HardcoreProgressionMod.RAW_DIAMOND_SHARD.get(), count));
            } else {
                modifiedLoot.add(stack);
            }
        }
        return modifiedLoot;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC.get();
    }
}
