package cn.ksmcbrigade.rd_example.mixin;

import cn.ksmcbrigade.rd_example.ExampleMod;
import com.mojang.rubydung.RubyDung;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = RubyDung.class,remap = false)
public class RdMixin {
	@Inject(method = "init",at = @At("TAIL"))
	public void init(CallbackInfo ci){
		ExampleMod.LOGGER.info("Hello RudyDung!");
	}
}
