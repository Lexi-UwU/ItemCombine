/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.lexicat.itemcombine.init;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.lexicat.itemcombine.block.entity.CombininatorBlockEntity;
import net.lexicat.itemcombine.ItemcombineMod;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;

public class ItemcombineModBlockEntities {
	public static BlockEntityType<CombininatorBlockEntity> COMBININATOR;

	public static void load() {
		COMBININATOR = register("combininator", ItemcombineModBlocks.COMBININATOR, CombininatorBlockEntity::new);
	}

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> BlockEntityType<T> register(String registryname, Block block, FabricBlockEntityTypeBuilder.Factory<? extends T> supplier) {
		return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath(ItemcombineMod.MODID, registryname), FabricBlockEntityTypeBuilder.<T>create(supplier, block).build());
	}
}