package dev.olivietort;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public final class OlivieTortClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath("olivietort", "practice_hud"),
            (graphics, deltaTracker) -> {
                Minecraft minecraft = Minecraft.getInstance();
                if (minecraft.player == null || minecraft.level == null) {
                    graphics.text(minecraft.font, "olivieTort | waiting for world", 8, 8, 0xFFFFFF);
                    return;
                }

                var position = minecraft.player.position();
                String line = String.format(
                    "olivieTort  |  FPS %d  |  XYZ %.1f / %.1f / %.1f",
                    minecraft.getFps(), position.x, position.y, position.z
                );
                graphics.text(minecraft.font, line, 8, 8, 0xFFFFFF);
            }
        );
    }
}
