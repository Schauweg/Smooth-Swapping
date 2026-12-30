package dev.shwg.smoothswapping.api;

import dev.shwg.smoothswapping.swap.SwapRenderer;
import net.minecraft.world.item.ItemStack;

/**
 * Public API of Smooth Swapping for other mods. Everything outside this package is internal and may change
 * in any version.
 */
public final class SmoothSwappingApi {

    private SmoothSwappingApi() {}

    /**
     * Whether this stack is currently being drawn as a flying item, i.e. an item that is animating from one
     * slot (or the cursor) to another.
     * <p>
     * Only meaningful <b>during</b> the draw call of that item, for example in a mixin at the head of
     * {@code GuiGraphics.renderItem(ItemStack, int, int)} / {@code renderItem(ItemStack, int, int, int)}
     * (named {@code item(...)} on 26.x). Slot swaps are drawn through the overload with the seed, cursor swaps
     * through the one without, so check both. Outside of drawing a flying item, this always returns {@code false}.
     * <p>
     * The flight is applied through the current pose: the {@code x}/{@code y} of the draw call are the item's
     * destination. Drawing at {@code x}/{@code y} with the same graphics lands on the flying item, since the pose
     * is applied automatically. If you need the actual screen coordinates (e.g. to draw something later in
     * another pass), transform {@code x}/{@code y} with the current pose.
     *
     * <pre>{@code
     * @Inject(method = "renderItem(Lnet/minecraft/world/item/ItemStack;II)V", at = @At("HEAD"))
     * private void onRenderItem(ItemStack stack, int x, int y, CallbackInfo ci) {
     *     if (SmoothSwappingApi.isSwapStack(stack)) {
     *         // this draw call is a flying item
     *     }
     * }
     * }</pre>
     *
     * @param stack the stack passed to the item draw call
     * @return {@code true} if this exact stack is the flying item being drawn right now
     */
    public static boolean isSwapStack(ItemStack stack) {
        return SwapRenderer.isDrawingFlying(stack);
    }

}
