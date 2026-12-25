package com.itemdupe;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;

public class ItemDupe implements ModInitializer {
    @Override
    public void onInitialize() {
        PayloadTypeRegistry.serverboundPlay().register(DupePayload.TYPE, DupePayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(DupePayload.TYPE, (payload, context) -> {
            ServerPlayer player = context.player();
            ItemStack held = player.getMainHandItem();
            if (held.isEmpty() || player.isSpectator() || !player.isAlive()) return;

            // Копия всего стака (с чарами и содержимым), оригинал остаётся в руке
            ItemEntity drop = new ItemEntity(player.level(),
                    player.getX(), player.getEyeY() - 0.3, player.getZ(), held.copy());
            drop.setDeltaMovement(player.getLookAngle().scale(0.3));
            drop.setPickUpDelay(40); // 2 секунды, чтобы не подобрать сразу
            player.level().addFreshEntity(drop);
        });
    }
}
