package dev.tr7zw.itemswapper.overlay;

import java.util.function.BiConsumer;

import dev.tr7zw.itemswapper.ItemSwapperSharedMod;
import dev.tr7zw.itemswapper.ItemSwapperUI;
import dev.tr7zw.itemswapper.compat.*;
import dev.tr7zw.trender.gui.client.abs.*;
import net.minecraft.network.chat.Component;

public abstract class ItemSwapperUIAbstractInput extends AbstractScreen
        implements ItemSwapperUI, ScreenCompatibilityProvider {

    private BiConsumer<Integer, Integer> vCursorHandler = null;

    protected ItemSwapperUIAbstractInput(Component component) {
        super(component);
    }

    //? if >= 1.21.6 {

    //? if < 26.1 {

    /*@Override
    *///? }
    protected void renderBlurredBackground(net.minecraft.client.gui.GuiGraphicsExtractor guiGraphics) {
        // No blur
    }
    //? }

    //? if >= 1.21.10 {

    //? if >= 26.3 {
    private final int BUTTON_LEFT = com.mojang.blaze3d.platform.InputConstants.MOUSE_BUTTON_LEFT;
    private final int BUTTON_RIGHT = com.mojang.blaze3d.platform.InputConstants.MOUSE_BUTTON_RIGHT;
    private final int BUTTON_MIDDLE = com.mojang.blaze3d.platform.InputConstants.MOUSE_BUTTON_MIDDLE;
    //? } else {
    /*
    private final int BUTTON_LEFT = 0;
    private final int BUTTON_RIGHT = 1;
    private final int BUTTON_MIDDLE = 2;
     *///? }

    @Override
    public boolean mouseClicked(net.minecraft.client.input.MouseButtonEvent mouseButtonEvent, boolean bl) {
        int button = mouseButtonEvent.buttonInfo().button();
        if (button == BUTTON_LEFT) {
            ItemSwapperSharedMod.instance.getClientUiManager().onPrimaryClick(this, false);
        } else if (button == BUTTON_RIGHT || button == BUTTON_MIDDLE) {
            onSecondaryClick();
        }
        return true;
    }
    //? }

    //? if < 1.21.10 {

    /*@Override
    *///? }
    public boolean mouseClicked(double d, double e, int i) {
        if (i == 0) {
            ItemSwapperSharedMod.instance.getClientUiManager().onPrimaryClick(this, false);
        } else if (i == 1 || i == 2) {
            onSecondaryClick();
        }
        return true;
    }

    public void registerVCursorHandler(BiConsumer<Integer, Integer> cons) {
        this.vCursorHandler = cons;
    }

    public void handleMouseTeleport(int x, int y) {
        if (vCursorHandler != null) {
            vCursorHandler.accept(x, y);
        }
    }

    public boolean hasVCursorHandler() {
        return vCursorHandler != null;
    }

    //? if >= 1.20.2 {

    @Override
    public boolean mouseScrolled(double d, double e, double f, double g) {
        onScroll(g);
        return true;
    }
    //? } else {
    /*
    @Override
    public boolean mouseScrolled(double d, double e, double f) {
        onScroll(f);
        return true;
    }
    *///? }

    public abstract void processRemoteUpdate();

}
