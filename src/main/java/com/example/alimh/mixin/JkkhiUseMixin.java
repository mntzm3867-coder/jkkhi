package com.example.alimh.mixin;

import net.minecraft.world.item.EnderEyeItem;
import com.example.alimh.Jkkhi;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.Item;

@Mixin(EnderEyeItem.class)
public abstract class JkkhiUseMixin {
	// تأثير عند الاستخدام الفعلي (نجح استخدام العنصر) — توقيع use متحقق لكل إصدار
	@Inject(method = "use", at = @At("RETURN"))
	private void jkkhi$afterUse(Level level, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {
		if (player.level().isClientSide) return;
		InteractionResultHolder<ItemStack> res = cir.getReturnValue();
		if (res == null || !res.getResult().consumesAction()) return;
		jkkhi$apply(player);
	}

	private void jkkhi$apply(Player player) {
		player.addEffect(new MobEffectInstance(MobEffects.none, 240, 1, false, true, true));
	}
}
