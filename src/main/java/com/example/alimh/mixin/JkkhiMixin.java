package com.example.alimh.mixin;

import com.example.alimh.Jkkhi;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PotionBrewing.class)
public class JkkhiMixin {
	@Inject(method = "addVanillaMixes", at = @At("TAIL"))
	private static void jkkhi$addBrewingMix(PotionBrewing.Builder builder, CallbackInfo ci) {
		// جرعة عادية (AWKWARD) + مسحوق التوهج ← جرعة ender_item المخصصة
		builder.addMix(Potions.AWKWARD, Items.GLOWSTONE_DUST, BuiltInRegistries.POTION.wrapAsHolder(Jkkhi.ENDER_POTION));
	}
}
