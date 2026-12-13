package com.therealcthulhu.timbertreasures.datagen;

import com.therealcthulhu.timbertreasures.block.ModBlocks;
import com.therealcthulhu.timbertreasures.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    /**
     * Create a new provider.
     *
     * @param packOutput     the output location
     * @param lookupProvider a {@linkplain CompletableFuture} supplying the registries
     */
    protected ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather() {
        this.builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(ModItems.DIRT_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.STONE_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.GRAVEL_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.CLAY_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.SAND_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.BONE_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.STRING_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.COAL_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.IRON_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.GOLD_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.COPPER_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.REDSTONE_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.DIAMOND_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.EMERALD_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.QUARTZ_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.LAPIS_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.AMETHYST_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.TIN_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.LEAD_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.OSMIUM_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.URANIUM_ACORN.getId(), new Compostable(0.3f), false)
                .add(ModItems.FLUORITE_ACORN.getId(), new Compostable(0.3f), false)

                .add(ModBlocks.DIRT_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.STONE_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.GRAVEL_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.CLAY_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.SAND_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.BONE_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.STRING_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.COAL_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.IRON_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.GOLD_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.COPPER_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.REDSTONE_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.DIAMOND_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.EMERALD_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.QUARTZ_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.LAPIS_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.AMETHYST_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.TIN_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.LEAD_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.OSMIUM_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.URANIUM_LEAVES.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.FLUORITE_LEAVES.getId(), new Compostable(0.3f), false)

                .add(ModBlocks.DIRT_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.STONE_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.GRAVEL_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.CLAY_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.SAND_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.BONE_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.STRING_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.COAL_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.IRON_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.GOLD_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.COPPER_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.REDSTONE_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.DIAMOND_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.EMERALD_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.QUARTZ_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.LAPIS_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.AMETHYST_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.TIN_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.LEAD_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.OSMIUM_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.URANIUM_SAPLING.getId(), new Compostable(0.3f), false)
                .add(ModBlocks.FLUORITE_SAPLING.getId(), new Compostable(0.3f), false)
                ;
    }
}
