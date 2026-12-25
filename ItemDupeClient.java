package com.itemdupe.client;

import com.itemdupe.DupePayload;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class ItemDupeClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("itemdupe", "main"));
        KeyMapping dupeKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.itemdupe.dupe", InputConstants.Type.KEYBOARD, InputConstants.KEY_K, category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (dupeKey.consumeClick()) {
                if (client.player != null && ClientPlayNetworking.canSend(DupePayload.TYPE)) {
                    ClientPlayNetworking.send(DupePayload.INSTANCE);
                }
            }
        });
    }
}
