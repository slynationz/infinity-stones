package com.prospira.infinitystones;

import com.google.common.base.Suppliers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;
import java.util.function.Supplier;

public class ChestStoneModifier extends LootModifier {
    public static final Supplier<Codec<ChestStoneModifier>> CODEC = Suppliers.memoize(() ->
            RecordCodecBuilder.create(inst -> codecStart(inst).and(inst.group(
                    Codec.STRING.listOf().fieldOf("tables").forGetter(m -> m.tables),
                    ResourceLocation.CODEC.fieldOf("item").forGetter(m -> m.item),
                    Codec.STRING.fieldOf("key").forGetter(m -> m.key)
            )).apply(inst, ChestStoneModifier::new)));

    private final List<String> tables;
    private final ResourceLocation item;
    private final String key;

    public ChestStoneModifier(LootItemCondition[] conditions, List<String> tables, ResourceLocation item, String key) {
        super(conditions);
        this.tables = tables;
        this.item = item;
        this.key = key;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot, LootContext context) {
        ResourceLocation id = context.getQueriedLootTableId();
        if (!tables.contains(id.toString())) return loot;
        StoneWorldData data = StoneWorldData.get(context.getLevel().getServer());
        if (data.isClaimed(key)) return loot;
        if (context.getRandom().nextFloat() >= StoneConfig.chance(key)) return loot;
        Item stone = ForgeRegistries.ITEMS.getValue(item);
        if (stone == null || !data.tryClaim(key)) return loot;
        loot.add(new ItemStack(stone));
        return loot;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return ModLootModifiers.CHEST_STONE.get();
    }
}