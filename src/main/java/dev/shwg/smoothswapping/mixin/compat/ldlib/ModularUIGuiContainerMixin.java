package dev.shwg.smoothswapping.mixin.compat.ldlib;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/*? if >=1.20 && <1.21.2 {*/
/*import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.shwg.shwgconfig.render.GenericGraphics;
import dev.shwg.shwgconfig.render.GraphicsAccessor;
import dev.shwg.smoothswapping.swap.SwapRenderer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "com.lowdragmc.lowdraglib.gui.modular.ModularUIGuiContainer", remap = false)
public abstract class ModularUIGuiContainerMixin {

    @WrapMethod(method = "renderFloatingItem", require = 0)
    private void smoothswapping$wrapMouseFloatingItem(
            GuiGraphics graphics,
            ItemStack stack,
            int x,
            int y,
            String amountText,
            Operation<Void> original
    ) {
        GenericGraphics genericGraphics = ((GraphicsAccessor) graphics).shwgConfigs$getGraphics();
        SwapRenderer.swapMouseRenderItemAndDecorations(genericGraphics, stack, x, y, amountText,
                (itemStack, text) -> original.call(graphics, itemStack, x, y, text));
    }

    @Inject(
            method = "renderItemStackOnMouse",
            require = 0,
            at = @At("TAIL")
    )
    private void smoothswapping$flushDeferred(GuiGraphics graphics, int mouseX, int mouseY, CallbackInfo ci) {
        SwapRenderer.flushLegacyDeferred();
    }
}
*//*?} else {*/
@Pseudo
@Mixin(targets = "com.lowdragmc.lowdraglib.gui.modular.ModularUIGuiContainer", remap = false)
public abstract class ModularUIGuiContainerMixin {
}
/*?}*/
