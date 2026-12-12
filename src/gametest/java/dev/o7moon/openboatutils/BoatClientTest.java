package dev.o7moon.openboatutils;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;

public class BoatClientTest implements FabricClientGameTest {
    @Override
    public void runTest(ClientGameTestContext context) {
        try (var world = context.worldBuilder().create()) {
            world.getConnection().waitForChunksDownload();
            var server = world.getServer();
            server.runCommand("execute at @p run summon minecraft:oak_boat ~ ~ ~");
            server.runCommand("ride @p mount @e[type=minecraft:oak_boat,limit=1]");
            context.waitFor(client -> client.player.getVehicle() instanceof AbstractBoat);
            context.runOnClient(client -> {
                if (OpenBoatUtils.instance.getActiveContext() != null || client.player.getVehicle().maxUpStep() != 0f) {
                    throw new AssertionError("Boat settings must be inactive on join");
                }
            });
            float width = context.computeOnClient(client -> client.player.getVehicle().getBbWidth());

            server.runCommand("execute as @p run boatmode RALLY");
            server.runCommand("execute as @p run setscale 0.5");
            context.waitFor(client -> client.player.getVehicle() instanceof AbstractBoat boat
                    && boat.maxUpStep() == 1.25f && boat.getBbWidth() == width * 0.5f);

            double startX = context.computeOnClient(client -> client.player.getVehicle().getX());
            server.runCommand("execute as @p run applyimpulse 0.4 0 0");
            context.waitFor(client -> client.player.getVehicle() instanceof AbstractBoat boat
                    && boat.getX() > startX + 0.1);

            server.runCommand("execute as @p run reset");
            context.waitFor(client -> client.player.getVehicle() instanceof AbstractBoat boat
                    && boat.maxUpStep() == 0f && boat.getBbWidth() == width
                    && OpenBoatUtils.instance.getActiveContext() == null);
        }
    }
}
