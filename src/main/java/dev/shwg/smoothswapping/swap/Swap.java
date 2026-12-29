package dev.shwg.smoothswapping.swap;

import dev.shwg.smoothswapping.SmoothSwapping;
import dev.shwg.smoothswapping.util.ItemStackUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class Swap {

    private final SwapPoint source;
    private final SwapPoint target;
    private final ItemStack stack;
    private final float sourceX;
    private final float sourceY;
    private final long startTime;
    private final long duration;

    private Swap(SwapPoint source, SwapPoint target, ItemStack stack, float sourceX, float sourceY, long startTime, long duration) {
        this.source = source;
        this.target = target;
        this.stack = stack.copy();
        this.sourceX = sourceX;
        this.sourceY = sourceY;
        this.startTime = startTime;
        this.duration = Math.max(1, duration);
    }

    private Swap(SwapPoint source, SwapPoint target, ItemStack stack, float sourceX, float sourceY, int targetX, int targetY, long startTime) {
        this(source, target, stack, sourceX, sourceY, startTime, durationFor(sourceX, sourceY, targetX, targetY));
    }

    private static long durationFor(float sourceX, float sourceY, int targetX, int targetY) {
        float distance = (float) Math.hypot(sourceX - targetX, sourceY - targetY);
        return SmoothSwapping.CONFIG.swapDuration(distance);
    }

    public static Swap of(SwapPoint source, SwapPoint target, ItemStack stack, float sourceX, float sourceY, int targetX, int targetY, long startTime) {
        return new Swap(source, target, stack, sourceX, sourceY, targetX, targetY, startTime);
    }

    public static Swap slotToSlot(Slot from, Slot to, ItemStack stack) {
        return new Swap(SwapPoint.slot(from.index), SwapPoint.slot(to.index), stack, from.x, from.y, to.x, to.y, SwapManager.getFrameTime());
    }

    // mouseX/Y: cursor position now, only used to estimate the distance (the target moves)
    public static Swap slotToCursor(Slot sourceSlot, int mouseX, int mouseY, ItemStack stack) {
        return new Swap(SwapPoint.slot(sourceSlot.index), SwapPoint.CURSOR, stack,
                sourceSlot.x, sourceSlot.y, mouseX, mouseY, SwapManager.getFrameTime());
    }

    // mouseX/Y: where the carried item was, used as the start position
    public static Swap cursorToSlot(int mouseX, int mouseY, Slot targetSlot, ItemStack stack) {
        return new Swap(SwapPoint.CURSOR, SwapPoint.slot(targetSlot.index), stack,
                mouseX, mouseY, targetSlot.x, targetSlot.y, SwapManager.getFrameTime());
    }

    // Continues items that were still in flight: starts where they are now, not at the source slot
    public static Swap redirected(SwapPoint source, SwapPoint target, ItemStack stack, float sourceX, float sourceY, int targetX, int targetY) {
        return new Swap(source, target, stack, sourceX, sourceY, targetX, targetY, SwapManager.getFrameTime());
    }

    public SwapPoint source() {
        return source;
    }

    public SwapPoint target() {
        return target;
    }

    public float progress(long now) {
        return Mth.clamp((now - startTime) / (float) duration, 0f, 1f);
    }

    public boolean isFinished(long now) {
        return now - startTime >= duration;
    }

    public float offsetX(float targetX, float easingProgress) {
        return (sourceX - targetX) * (1f - easingProgress);
    }

    public float offsetY(float targetY, float easingProgress) {
        return (sourceY - targetY) * (1f - easingProgress);
    }

    public float currentX(float targetX, float easingProgress) {
        return targetX + offsetX(targetX, easingProgress);
    }

    public float currentY(float targetY, float easingProgress) {
        return  sourceY + offsetY(targetY, easingProgress);
    }

    public float easedProgress(long now) {
        return (float) SmoothSwapping.CONFIG.animationCurve.ease(progress(now));
    }

    public ItemStack stack() {
        return stack;
    }

    public int amount() {
        return stack.getCount();
    }

    public Swap withAmount(int amount) {
        return new Swap(source, target, ItemStackUtil.copyWithCount(stack, amount),
                sourceX, sourceY, startTime, duration);
    }

    @Override
    public String toString() {
        return "Swap{" + source + " -> " + target
                + ", " + stack
                + ", start=(" + sourceX + ", " + sourceY + ")"
                + ", " + duration + "ms}";
    }
}
