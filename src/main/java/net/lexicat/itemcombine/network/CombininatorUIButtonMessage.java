package net.lexicat.itemcombine.network;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.core.SectionPos;

import net.lexicat.itemcombine.procedures.CombineProcedureProcedure;
import net.lexicat.itemcombine.ItemcombineMod;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public record CombininatorUIButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<CombininatorUIButtonMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(ItemcombineMod.MODID, "combininator_ui_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, CombininatorUIButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, CombininatorUIButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new CombininatorUIButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<CombininatorUIButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final CombininatorUIButtonMessage message, final ServerPlayNetworking.Context context) {
		context.server().execute(() -> handleButtonAction(context.player(), message.buttonID, message.x, message.y, message.z));
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		// security measure to prevent arbitrary chunk generation
		if (!world.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z)))
			return;
		if (buttonID == 0) {

			CombineProcedureProcedure.execute(world, x, y, z);
		}
	}
}