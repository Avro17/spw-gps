package org.avro.spwgps.mixin;

import net.minecraft.client.multiplayer.ClientPacketListener;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = ClientPacketListener.class, priority = 1000)
public class ClientNetworkMixin {
}