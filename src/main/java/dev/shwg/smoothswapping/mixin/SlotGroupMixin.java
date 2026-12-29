package dev.shwg.smoothswapping.mixin;

import org.spongepowered.asm.mixin.Mixin;

/*? if >=26.4 {*/
/*import net.minecraft.client.gui.components.inventory.SlotGroup;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.shwg.smoothswapping.swap.SlotRenderContext;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.inventory.SlotWidget;

@Mixin(SlotGroup.class)
public abstract class SlotGroupMixin {

    @WrapOperation(method = "extractWidgetRenderState", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/components/inventory/SlotWidget;extractRenderState(Lnet/minecraft/client/gui/GuiGraphics;)V"))
    private void smoothswapping$slotContext(SlotWidget widget, GuiGraphics graphics, Operation<Void> original) {
        SlotRenderContext.run(widget.slot(), widget.getX() + 1, widget.getY() + 1,
                () -> original.call(widget, graphics));
    }
}
*//*?} else {*/
import net.minecraft.client.Minecraft;

@Mixin(Minecraft.class)
public abstract class SlotGroupMixin {
}

/*?}*/
