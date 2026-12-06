package net.lexicat.itemcombine.procedures;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class CombineProcedureProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double temp = 0;
		BlockState tempBlock = Blocks.AIR.defaultBlockState();
		temp = x;
		temp = y;
		temp = z;
		tempBlock = (world.getBlockState(BlockPos.containing(x, y, z)));
		String slot0Item = "";
		net.minecraft.world.level.block.entity.BlockEntity _be = world.getBlockEntity(new net.minecraft.core.BlockPos((int) x, (int) y, (int) z));
		if (_be instanceof net.minecraft.world.Container _inv && _inv.getContainerSize() > 0) {
			net.minecraft.world.item.ItemStack _stack = _inv.getItem(0);
			if (!_stack.isEmpty()) {
				slot0Item = _stack.getHoverName().getString();
			}
		}
		try {
			// Replace these with your MCreator procedure slot/inventory values
			//String slot0Item = "minecraft:air";
			int slot0Count = 0;
			String slot1Item = "minecraft:air";
			int slot1Count = 0;
			// Escape quotes/backslashes in item names before building JSON
			String safeSlot0Item = slot0Item.replace("\\", "\\\\").replace("\"", "\\\"");
			String safeSlot1Item = slot1Item.replace("\\", "\\\\").replace("\"", "\\\"");
			String jsonPayload = "{" + "\"slot0\":{\"item\":\"" + safeSlot0Item + "\",\"count\":" + slot0Count + "}," + "\"slot1\":{\"item\":\"" + safeSlot1Item + "\",\"count\":" + slot1Count + "}" + "}";
			java.net.http.HttpClient client = java.net.http.HttpClient.newBuilder().connectTimeout(java.time.Duration.ofSeconds(10)).build();
			java.net.http.HttpRequest request = java.net.http.HttpRequest.newBuilder().uri(java.net.URI.create("http://127.0.0.1:5000/combine")).timeout(java.time.Duration.ofSeconds(10)).header("Content-Type", "application/json")
					.header("Accept", "application/json").POST(java.net.http.HttpRequest.BodyPublishers.ofString(jsonPayload)).build();
			java.net.http.HttpResponse<String> response = client.send(request, java.net.http.HttpResponse.BodyHandlers.ofString());
			int statusCode = response.statusCode();
			String responseBody = response.body();
			System.out.println("HTTP POST Status: " + statusCode);
			System.out.println("HTTP POST Body: " + responseBody);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}