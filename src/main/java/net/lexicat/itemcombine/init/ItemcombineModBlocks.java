/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.lexicat.itemcombine.init;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.lexicat.itemcombine.block.CombininatorBlock;
import net.lexicat.itemcombine.ItemcombineMod;

import java.util.function.Function;

public class ItemcombineModBlocks {
	public static Block COMBININATOR;

	public static void load() {
		COMBININATOR = register("combininator", CombininatorBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> B register(String name, Function<BlockBehaviour.Properties, B> supplier) {
		return (B) Blocks.register(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(ItemcombineMod.MODID, name)), (Function<BlockBehaviour.Properties, Block>) supplier, BlockBehaviour.Properties.of());
	}
}