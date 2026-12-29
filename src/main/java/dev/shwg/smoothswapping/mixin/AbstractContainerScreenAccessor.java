package dev.shwg.smoothswapping.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Set;

/*? if >=26.4 */
//import net.minecraft.client.gui.components.inventory.SlotWidget;
/*? else */
import net.minecraft.world.inventory.Slot;

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {

    @Accessor("isQuickCrafting")
    boolean smoothswapping$isQuickCrafting();

    @Accessor("quickCraftSlots")
    /*~ if >=26.4 '<Slot>' -> '<SlotWidget>'*/
    Set<Slot> smoothswapping$getQuickCraftSlots();

    @Accessor("leftPos")
    int smoothswapping$getLeftPos();

    @Accessor("topPos")
    int smoothswapping$getTopPos();
}
