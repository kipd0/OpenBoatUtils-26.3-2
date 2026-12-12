package dev.o7moon.openboatutils;

import dev.o7moon.openboatutils.network.ClientboundSettingsPacket;
import io.netty.buffer.Unpooled;
import net.minecraft.SharedConstants;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.entity.AbstractBoatRenderer;
import net.minecraft.client.renderer.entity.state.BoatRenderState;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.Identifier;
import net.minecraft.server.Bootstrap;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompatibilityTest {
    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void loadsClientAndIntegratedServerMixins() {
        assertTrue(GetStepHeight.class.isAssignableFrom(AbstractBoat.class));
        assertTrue(GetNearbySetting.class.isAssignableFrom(AbstractBoat.class));
        assertTrue(ScaledBoatRenderState.class.isAssignableFrom(BoatRenderState.class));
        // Force Knot to transform the remaining targets without opening a window.
        for (Class<?> target : new Class<?>[] {ClientLevel.class, AbstractBoatRenderer.class, ServerGamePacketListenerImpl.class}) {
            target.getDeclaredMethods();
        }
    }

    @Test
    void readsSettingsAndResetsToVanilla() {
        StoredContext context = new StoredContext(Identifier.parse("openboatutils:test"));
        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        try {
            buf.writeShort(1);
            buf.writeFloat(1.25f);
            buf.writeShort(31);
            buf.writeUtf("minecraft:pig,minecraft:cow");
            ClientboundSettingsPacket.handleContextPacket(context, buf, false);
            ClientboundSettingsPacket.handleContextPacket(context, buf, false);
            assertEquals(1.25f, context.getStepSize());
            assertTrue(context.isEntityTypeFiltered(EntityTypes.PIG));
            assertTrue(context.isEntityTypeFiltered(EntityTypes.COW));
            assertFalse(buf.isReadable());
            context.applyFrom(ISettingContext.VANILLA);
            assertEquals(0f, context.getStepSize());
            assertFalse(context.isEntityTypeFiltered(EntityTypes.PIG));
        } finally {
            buf.release();
        }
    }
}
