package dev.o7moon.openboatutils.mixin;

import dev.o7moon.openboatutils.OpenBoatUtils;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(ServerGamePacketListenerImpl.class)
public class ServerPlayNetworkHandlerMixin {
    @Shadow public ServerPlayer player;

    @ModifyConstant(method = "handleMoveVehicle", constant = @Constant(doubleValue = 0.0625))
    private double preventMovedWrongly(double constant) {
        // Only the local rider needs extra tolerance for custom boat steps.
        if (player.getVehicle() instanceof AbstractBoat && player.level().getServer().isSingleplayerOwner(player.nameAndId())
                && OpenBoatUtils.instance.getActiveContext() != null) {
            return Double.MAX_VALUE;
        }
        return constant;
    }
}
