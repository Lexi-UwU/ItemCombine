package net.lexicat.itemcombine.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import net.lexicat.itemcombine.world.inventory.CombininatorUIMenu;
import net.lexicat.itemcombine.network.CombininatorUIButtonMessage;
import net.lexicat.itemcombine.init.ItemcombineModScreens;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class CombininatorUIScreen extends AbstractContainerScreen<CombininatorUIMenu> implements ItemcombineModScreens.FabricScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_convert;
	private static final Identifier BACKGROUND = Identifier.parse("itemcombine:textures/screens/combininator_ui.png");

	public CombininatorUIScreen(CombininatorUIMenu container, Inventory inventory, Component text) {
		super(container, inventory, text, 176, 166);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		int key = event.key();
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(event);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		guiGraphics.text(this.font, Component.translatable("gui.itemcombine.combininator_ui.label_empty"), 55, 33, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.itemcombine.combininator_ui.label_empty1"), 98, 33, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_convert = Button.builder(Component.translatable("gui.itemcombine.combininator_ui.button_convert"), e -> {
			int x = CombininatorUIScreen.this.x;
			int y = CombininatorUIScreen.this.y;
			if (true) {
				ClientPlayNetworking.send(new CombininatorUIButtonMessage(0, x, y, z));
				CombininatorUIButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 56, this.topPos + 57, 60, 20).build();
		this.addRenderableWidget(button_convert);
	}
}