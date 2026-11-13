package com.example.item;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class LightningStickItem extends Item {
	public static final double MAX_DISTANCE = 50.0;

	public LightningStickItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		return strike(level, player);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		return strike(context.getLevel(), context.getPlayer());
	}

	private static InteractionResult strike(Level level, Player player) {
		if (level.isClientSide()) {
			return InteractionResult.SUCCESS;
		}

		Vec3 start = player.getEyePosition();
		Vec3 end = start.add(player.getViewVector(1.0F).scale(MAX_DISTANCE));
		BlockHitResult hit = level.clip(new ClipContext(start, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player));

		if (hit.getType() != HitResult.Type.BLOCK) {
			return InteractionResult.PASS;
		}

		BlockPos pos = hit.getBlockPos();
		LightningBolt lightning = EntityTypes.LIGHTNING_BOLT.create((ServerLevel) level, EntitySpawnReason.TRIGGERED);
		if (lightning == null) {
			return InteractionResult.FAIL;
		}

		lightning.snapTo(Vec3.atBottomCenterOf(pos));
		if (player instanceof ServerPlayer serverPlayer) {
			lightning.setCause(serverPlayer);
		}
		level.addFreshEntity(lightning);

		return InteractionResult.SUCCESS;
	}
}
