package mix.smoothhotbar;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;

final class ModernSprites {
    private ModernSprites() {
    }

    static void blit(GuiGraphicsExtractor graphics, Identifier sprite, int x, int y, int width, int height) {
        graphics.blitSprite(GuiPipeline.TEXTURED, sprite, x, y, width, height);
    }

    static void blitPartial(GuiGraphicsExtractor graphics, Identifier sprite,
                            int textureWidth, int textureHeight, int u, int v,
                            int x, int y, int width, int height) {
        graphics.blitSprite(GuiPipeline.TEXTURED, sprite,
                textureWidth, textureHeight, u, v, x, y, width, height);
    }
}
