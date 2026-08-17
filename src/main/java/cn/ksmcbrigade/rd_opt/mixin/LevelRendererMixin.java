package cn.ksmcbrigade.rd_opt.mixin;

import cn.ksmcbrigade.rd_opt.ArgonOptMod;
import com.mojang.rubydung.Player;
import com.mojang.rubydung.level.Chunk;
import com.mojang.rubydung.level.Frustum;
import com.mojang.rubydung.level.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LevelRenderer.class, remap = false)
public abstract class LevelRendererMixin {

	@Shadow
	private Chunk[] chunks;

	@Shadow
	private int xChunks;

	@Shadow
	private int yChunks;

	@Shadow
	private int zChunks;

	@Inject(method = "render",at = @At("HEAD"),cancellable = true)
	public void render(Player player, int layer, CallbackInfo ci) {
		Chunk.rebuiltThisFrame = 0;
		Frustum frustum = Frustum.getFrustum();
		int radius = ArgonOptMod.renderRadius;
		int cx = (int) player.x >> 4;
		int cz = (int) player.z >> 4;

		for (int dx = -radius; dx <= radius; dx++) {
			for (int dz = -radius; dz <= radius; dz++) {
				int x = cx + dx;
				int z = cz + dz;
				if (x < 0 || x >= xChunks || z < 0 || z >= zChunks) continue;

				for (int y = 0; y < yChunks; y++) {
					Chunk chunk = chunks[(x + y * xChunks) * zChunks + z];
					if (frustum.cubeInFrustum(chunk.aabb)) {
						chunk.render(layer);
					}
				}
			}
		}
		ci.cancel();
	}
}
