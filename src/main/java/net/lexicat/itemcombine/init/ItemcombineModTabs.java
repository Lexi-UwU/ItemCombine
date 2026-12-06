/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.lexicat.itemcombine.init;

import net.minecraft.world.item.CreativeModeTabs;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

public class ItemcombineModTabs {
	public static void load() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(tabData -> {
			tabData.accept(ItemcombineModBlocks.COMBININATOR.asItem());
		});
	}
}