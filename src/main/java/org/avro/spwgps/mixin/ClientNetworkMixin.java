package org.avro.spwgps.mixin;

import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = ClientPlayNetworkHandler.class, priority = 1000)
public class ClientNetworkMixin {
}
