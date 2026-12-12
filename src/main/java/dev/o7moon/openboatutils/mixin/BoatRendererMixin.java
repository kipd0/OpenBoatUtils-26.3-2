package dev.o7moon.openboatutils.mixin;

import dev.o7moon.openboatutils.ISettingContext;
import dev.o7moon.openboatutils.OpenBoatUtils;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.entity.AbstractBoatRenderer;
import net.minecraft.client.renderer.entity.state.BoatRenderState;
import dev.o7moon.openboatutils.ScaledBoatRenderState;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import com.mojang.blaze3d.vertex.PoseStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractBoatRenderer.class)
public abstract class BoatRendererMixin {

    @Unique private float openBoatUtils$getScale(AbstractBoat boat) {
        @Nullable ISettingContext boatContext = OpenBoatUtils.instance.getEntityContext(boat.getUUID());

        if (boatContext != null) {
            return boatContext.getScale();
        }

        @Nullable ISettingContext context = OpenBoatUtils.instance.getActiveContext();

        if (context != null) {
            return context.getScale();
        }

        return 1f;
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/BoatRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V", at = @At("HEAD"))
    private void preRender(BoatRenderState state, PoseStack matrices, SubmitNodeCollector renderCommandQueue, CameraRenderState cameraRenderState, CallbackInfo ci) {
        float scale = ((ScaledBoatRenderState) state).openBoatUtils$getScale();
        matrices.pushPose();

        if (scale < 0) {
            matrices.translate(0, 0.5625 * -scale, 0);
        }

        matrices.scale(scale, scale, scale);

        if (scale < 0) {
            matrices.translate(0, 0.5625 * scale, 0);
        }
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/BoatRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V", at = @At("RETURN"))
    private void postRender(BoatRenderState state, PoseStack matrices, SubmitNodeCollector renderCommandQueue, CameraRenderState cameraRenderState, CallbackInfo ci) {
        matrices.popPose();
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/vehicle/boat/AbstractBoat;Lnet/minecraft/client/renderer/entity/state/BoatRenderState;F)V", at = @At("RETURN"))
    private void populateScale(AbstractBoat entity, BoatRenderState state,
                               float tickDelta, CallbackInfo ci) {

        ((ScaledBoatRenderState) state).openBoatUtils$setScale(
                openBoatUtils$getScale(entity)
        );
    }
}
