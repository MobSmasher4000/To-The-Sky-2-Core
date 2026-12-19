package org.mob.to_the_sky_2_core.screen.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import org.mob.to_the_sky_2_core.screen.menu.NexusFactoryControllerMenu;

import static org.mob.to_the_sky_2_core.ToTheSky2Core.resourceLocation;

public class NexusFactoryControllerScreen extends AbstractContainerScreen<NexusFactoryControllerMenu> {

    private static final ResourceLocation TEXTURE = resourceLocation("textures/gui/multiblock_gui.png");

    public NexusFactoryControllerScreen(NexusFactoryControllerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 173;
        this.imageHeight = 221;
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        guiGraphics.blit(TEXTURE, x, y, 0, 0, imageWidth, imageHeight);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int progress = menu.getProgress();
        int maxProgress = menu.getMaxProgress();

        String progressText = "Progress : " + progress + " / " + maxProgress;

        int textWidth = this.font.width(progressText);
        int textX = (this.imageWidth - textWidth) / 2;

        int textY = 40;

        guiGraphics.drawString(this.font, progressText, textX, textY, 4210752, false);
    }
}