package dev.shwg.smoothswapping.swap;

import com.mojang.blaze3d.platform.Window;
import dev.shwg.smoothswapping.SmoothSwapping;
import dev.shwg.smoothswapping.mixin.AbstractContainerScreenAccessor;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.inventory.Slot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.jetbrains.annotations.Nullable;

/*? if >=1.21.11 {*/
import net.minecraft.util.Util;
/*?} else {*/
/*import net.minecraft.Util;
*//*?}*/

public final class SwapManager {

    private static long frameTime;
    private static final Reference2ObjectOpenHashMap<Slot, List<Swap>> INVENTORY_SWAPS = new Reference2ObjectOpenHashMap<>();
    private static final List<Swap> CURSOR_SWAPS = new ArrayList<>();

    private static boolean errorReported;

    private SwapManager() {
    }

    public static void onFrame(AbstractContainerScreen<?> screen) {
        SwapRenderer.beginFrame();

        try {
            if (!SmoothSwapping.CONFIG.modEnabled() || screen instanceof CreativeModeInventoryScreen) {
                reset();
                SwapDetector.invalidate();
                return;
            }

            frameTime = Util.getMillis();

            //removing swaps that arrived this frame
            CURSOR_SWAPS.removeIf(swap -> swap.isFinished(frameTime));
            INVENTORY_SWAPS.values().removeIf(swaps -> {
                swaps.removeIf(swap -> swap.isFinished(frameTime));
                return swaps.isEmpty();
            });

            int mouseX = mouseX();
            int mouseY = mouseY();

            var accessor = (AbstractContainerScreenAccessor) screen;
            int localX = mouseX - accessor.smoothswapping$getLeftPos() - 8;
            int localY = mouseY - accessor.smoothswapping$getTopPos() - 8;

            //run actual detection for this frame
            SwapDetector.detect(screen, localX, localY);
        } catch (Throwable throwable) {
            reportError(throwable);
            reset();
            SwapDetector.invalidate();
        }

    }

    private static int mouseX() {
        Minecraft mc = Minecraft.getInstance();
        Window window = mc.getWindow();
        /*? if >= 26.4 { */
        /*return (int) mc.mouseHandler.getScaledXPos(window);
        *//*? } else { */
        return (int) (mc.mouseHandler.xpos() * window.getGuiScaledWidth() / window.getScreenWidth());
        /*? } */
    }

    private static int mouseY() {
        Minecraft mc = Minecraft.getInstance();
        Window window = mc.getWindow();
        /*? if >= 26.4 { */
        /*return (int) mc.mouseHandler.getScaledYPos(window);
        *//*? } else { */
        return (int) (mc.mouseHandler.ypos() * window.getGuiScaledHeight() / window.getScreenHeight());
        /*? } */
    }

    public static long getFrameTime() {
        return frameTime;
    }

    public static List<Swap> getSwapsTo(Slot slot) {
        List<Swap> swaps = INVENTORY_SWAPS.get(slot);
        return swaps == null ? Collections.emptyList() : Collections.unmodifiableList(swaps);
    }

    public static boolean hasSwapsTo(Slot slot) {
        List<Swap> swaps = INVENTORY_SWAPS.get(slot);
        return swaps != null && !swaps.isEmpty();
    }

    public static List<Swap> getCursorSwaps() {
        return Collections.unmodifiableList(CURSOR_SWAPS);
    }

    public static List<Swap> finishSwapsTo(SwapPoint point) {
        List<Swap> swaps = swapListFor(point);
        if (swaps == null || swaps.isEmpty()) return Collections.emptyList();

        List<Swap> removed = List.copyOf(swaps);
        swaps.clear();
        return removed;
    }

    public static List<Swap> trimSwapsTo(SwapPoint point, int available) {
        List<Swap> swaps = swapListFor(point);
        if (swaps == null) return Collections.emptyList();

        int excess = -available;
        for (Swap swap : swaps) excess += swap.amount();
        List<Swap> removed = new ArrayList<>();
        for (int i = swaps.size() - 1; i >= 0 && excess > 0; i--) {
            Swap swap = swaps.get(i);
            int cut = Math.min(excess, swap.amount());
            excess -= cut;
            if (cut == swap.amount()) {
                removed.add(swap);
                swaps.remove(i);
            } else {
                removed.add(swap.withAmount(cut));
                swaps.set(i, swap.withAmount(swap.amount() - cut));
            }
        }
        return removed;
    }

    private static @Nullable List<Swap> swapListFor(SwapPoint point) {
        return switch (point.type()) {
            case SLOT -> INVENTORY_SWAPS.get(point.slot());
            case CURSOR -> CURSOR_SWAPS;
        };
    }

    public static void addSwap(Swap swap) {
        List<Swap> list = switch (swap.target().type()) {
            case SLOT -> slotList(swap.target().slot());
            case CURSOR -> CURSOR_SWAPS;
        };
        list.add(swap);
    }

    private static List<Swap> slotList(Slot slot) {
        return INVENTORY_SWAPS.computeIfAbsent(slot, k -> new ArrayList<>());
    }

    public static void reset() {
        INVENTORY_SWAPS.clear();
        CURSOR_SWAPS.clear();
    }

    private static void reportError(Throwable t) {
        if (errorReported) return;
        errorReported = true;
        SmoothSwapping.LOGGER.error("Smooth Swapping hit an error and reset its animations, please report this", t);
    }
}
