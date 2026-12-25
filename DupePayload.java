package com.itemdupe;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record DupePayload() implements CustomPacketPayload {
    public static final DupePayload INSTANCE = new DupePayload();
    public static final CustomPacketPayload.Type<DupePayload> TYPE =
            new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("itemdupe", "dupe"));
    public static final StreamCodec<RegistryFriendlyByteBuf, DupePayload> CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
