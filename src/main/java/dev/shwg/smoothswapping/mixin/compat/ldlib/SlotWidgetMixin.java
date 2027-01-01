package dev.shwg.smoothswapping.mixin.compat.ldlib;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/*? if >=1.20 && <1.21.2 {*/
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.shwg.smoothswapping.swap.SlotRenderContext;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "com.lowdragmc.lowdraglib.gui.widget.SlotWidget", remap = false)
public abstract class SlotWidgetMixin {

    @Shadow
    protected Slot slotReference;

    @WrapOperation(
            method = "drawInBackground",
            require = 0,
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/lowdragmc/lowdraglib/gui/util/DrawerHelper;drawItemStack(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/item/ItemStack;IIILjava/lang/String;)V"
            )
    )
    private void smoothswapping$wrapDrawItemStack(
            GuiGraphics graphics,
            ItemStack itemStack,
            int x,
            int y,
            int color,
            String altTxt,
            Operation<Void> original
    ) {
        if (this.slotReference == null
                || this.slotReference.x < -10000
                || this.getClass().getName().endsWith("PhantomSlotWidget")) {
            original.call(graphics, itemStack, x, y, color, altTxt);
            return;
        }

        SlotRenderContext.run(this.slotReference, x, y, () ->
                original.call(graphics, itemStack, x, y, color, altTxt)
        );
    }
}
*//*?} else {*/
@Pseudo
@Mixin(targets = "com.lowdragmc.lowdraglib.gui.widget.SlotWidget", remap = false)
public abstract class SlotWidgetMixin {
}
/*?}*/
