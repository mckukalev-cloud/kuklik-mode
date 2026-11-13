package com.example.item;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;

public class DarkTotemItem extends Item {
	private static final int FIRE_RESISTANCE_DURATION = 200;
	private static final int DOLPHINS_GRACE_DURATION = 60;
	private static final int WATER_BREATHING_DURATION = 100;
	private static final int EFFECT_REFRESH_THRESHOLD = 20;

	public DarkTotemItem(Item.Properties properties) {
		super(properties);
	}

	public static void registerEvents() {
		ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamageTaken, damageTaken, blocked) -> {
			if (damageTaken > 0.0F
					&& source.is(DamageTypeTags.IS_FIRE)
					&& entity instanceof ServerPlayer player
					&& hasTotem(player)) {
				player.addEffect(new MobEffectInstance(
						MobEffects.FIRE_RESISTANCE,
						FIRE_RESISTANCE_DURATION,
						0,
						false,
						false,
						true
				));
			}
		});

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				tickPlayer(player);
			}
		});
	}

	private static void tickPlayer(ServerPlayer player) {
		if (!hasTotem(player) || !player.isInWater()) {
			return;
		}

		ensureEffect(player, MobEffects.DOLPHINS_GRACE, DOLPHINS_GRACE_DURATION);

		if (player.getAirSupply() < player.getMaxAirSupply()) {
			ensureEffect(player, MobEffects.WATER_BREATHING, WATER_BREATHING_DURATION);
		}
	}

	public static boolean hasTotem(Player player) {
		return player.getOffhandItem().is(ModItems.DARK_TOTEM)
				|| player.getInventory().contains(stack -> stack.is(ModItems.DARK_TOTEM));
	}

	private static void ensureEffect(LivingEntity entity, Holder<MobEffect> effect, int duration) {
		MobEffectInstance active = entity.getEffect(effect);
		if (active == null || active.getDuration() < EFFECT_REFRESH_THRESHOLD) {
			entity.addEffect(new MobEffectInstance(effect, duration, 0, false, false, true));
		}
	}
}
