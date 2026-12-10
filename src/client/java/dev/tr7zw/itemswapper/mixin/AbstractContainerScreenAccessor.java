package dev.tr7zw.itemswapper.mixin;

//? if >= 26.4 {

import net.minecraft.client.gui.components.inventory.*;
//? }
import net.minecraft.client.gui.screens.inventory.*;
import net.minecraft.world.inventory.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.*;

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {

    //? if >= 26.4 {

    @Invoker("getHoveredSlot")
    SlotWidget itemswapper$getHoveredSlot();
    //? } else {
    /*@Accessor("hoveredSlot")
    Slot itemswapper$getHoveredSlot();
    *///? }

}
