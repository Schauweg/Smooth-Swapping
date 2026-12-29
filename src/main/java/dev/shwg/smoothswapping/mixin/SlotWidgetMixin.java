package dev.shwg.smoothswapping.mixin;

import org.spongepowered.asm.mixin.Mixin;

/*? if >=26.4 {*/
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.shwg.shwgconfig.render.GenericGraphics;
import dev.shwg.shwgconfig.render.GraphicsAccessor;
import dev.shwg.smoothswapping.swap.SlotRenderContext;
import dev.shwg.smoothswapping.swap.SwapRenderer;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SlotWidget.class)
public abstract class SlotWidgetMixin {

    @Shadow @Final private Slot slot;

    @WrapOperation(method = "extractWidgetRenderState", at = {
            @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;item(Lnet/minecraft/world/item/ItemStack;III)V"),
            @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;fakeItem(Lnet/minecraft/world/item/ItemStack;III)V")
    })
    private void smoothswapping$renderSlotItem(GuiGraphics guiGraphics, ItemStack itemStack, int x, int y, int seed, Operation<Void> original) {
        SlotRenderContext.markHandled();
        GenericGraphics graphics = ((GraphicsAccessor) guiGraphics).shwgConfigs$getGraphics();
        SwapRenderer.swapSlotRenderItem(graphics, itemStack, slot.x, slot.y, slot,
                stack -> original.call(guiGraphics, stack, x, y, seed));
    }

    @WrapOperation(method = "extractWidgetRenderState", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphics;itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"))
    private void smoothswapping$renderSlotItemDecoration(GuiGraphics guiGraphics, Font font, ItemStack itemStack, int x, int y, String countText, Operation<Void> original) {
        SlotRenderContext.markHandled();
        GenericGraphics graphics = ((GraphicsAccessor) guiGraphics).shwgConfigs$getGraphics();
        SwapRenderer.swapSlotRenderItemDecorations(graphics, font, itemStack, slot.x, slot.y, countText, slot,
                (stack, text) -> original.call(guiGraphics, font, stack, x, y, text));
    }
}
*//*?} else {*/
import net.minecraft.client.Minecraft;

@Mixin(Minecraft.class)
public abstract class SlotWidgetMixin {
}
/*?}*/
