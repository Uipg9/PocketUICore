package com.pocketuicore.compat;

import com.pocketcanvascore.render.PocketCanvas;
import com.pocketuicore.component.HudOverlayComponent;
import com.pocketuicore.render.GuiGraphicsAdapter;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.resources.Identifier;

public final class HudCompat {
    public static void register() {
        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath("pocketuicore", "main_overlay"),
            guiGraphics -> {
                GuiGraphicsAdapter renderCtx = new GuiGraphicsAdapter(
                        guiGraphics,
                        guiGraphics.deltaTracker().getGameTimeDeltaPartialTick(false));
                HudOverlayComponent.renderAll(new PocketCanvas(renderCtx));
            });
    }
}
