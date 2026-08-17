package cn.ksmcbrigade.rd_opt.mixin;

import cn.ksmcbrigade.rd_opt.ArgonOptMod;
import com.mojang.rubydung.HitResult;
import com.mojang.rubydung.Player;
import com.mojang.rubydung.RubyDung;
import com.mojang.rubydung.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = RubyDung.class, remap = false)
public abstract class RayCastMixin {

	@Shadow
	private Level level;

	@Shadow
	private Player player;

	@Shadow
	private HitResult hitResult;

	@Redirect(method = "render", at = @At(value = "INVOKE", target = "Lcom/mojang/rubydung/RubyDung;pick(F)V"))
	private void rayPick(RubyDung instance, float a) {
		this.hitResult = rayTrace(ArgonOptMod.pickReach);
	}

	@Unique
	private HitResult rayTrace(float reach) {
		float x = player.x;
		float y = player.y;
		float z = player.z;
		float pitch = player.xRot;
		float yaw = player.yRot;

		float pitchRad = (float) Math.toRadians(pitch);
		float yawRad = (float) Math.toRadians(yaw);

		float dx = (float) Math.sin(yawRad) * (float) Math.cos(pitchRad);
		float dy = -(float) Math.sin(pitchRad);
		float dz = -(float) Math.cos(yawRad) * (float) Math.cos(pitchRad);

		float step = 0.05f;
		for (float dist = 0; dist < reach; dist += step) {
			float cx = x + dx * dist;
			float cy = y + dy * dist;
			float cz = z + dz * dist;
			int bx = (int) Math.floor(cx);
			int by = (int) Math.floor(cy);
			int bz = (int) Math.floor(cz);

			if (level.isSolidTile(bx, by, bz)) {
				float cxCenter = bx + 0.5f;
				float cyCenter = by + 0.5f;
				float czCenter = bz + 0.5f;
				float dxCenter = cx - cxCenter;
				float dyCenter = cy - cyCenter;
				float dzCenter = cz - czCenter;
				float absDx = Math.abs(dxCenter);
				float absDy = Math.abs(dyCenter);
				float absDz = Math.abs(dzCenter);

				int face;
				if (absDx >= absDy && absDx >= absDz) {
					face = dxCenter > 0 ? 5 : 4;
				} else if (absDy >= absDx && absDy >= absDz) {
					face = dyCenter > 0 ? 1 : 0;
				} else {
					face = dzCenter > 0 ? 3 : 2;
				}
				return new HitResult(bx, by, bz, 0, face);
			}
		}
		return null;
	}
}
