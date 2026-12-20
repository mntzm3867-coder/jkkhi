package com.example.alimh;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Jkkhi implements ModInitializer {

	public static final String MOD_ID = "jkkhi";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	// العنصر الأصلي المستهدف — تعديل عنصر موجود (لا عنصر جديد)
	public static final Item TARGET_ITEM = BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", "ender_eye"));
	// 0 = بدون تغيير
	public static final int MAX_STACK = 64;
	public static final int USE_DURATION_TICKS = 0;
	public static final String[] LORE_LINES = {};

	@Override
	public void onInitialize() {
		LOGGER.info("[ModForge] item-mod ready: target=minecraft:ender_eye stack={} useDurationTicks={} loreLines={}", MAX_STACK, USE_DURATION_TICKS, LORE_LINES.length);
	}
}
