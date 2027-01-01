package dev.shwg.smoothswapping.swap;

import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;

public final class SwapPoint {

    public enum Type { SLOT, CURSOR }

    public static final SwapPoint CURSOR = new SwapPoint(Type.CURSOR, null);

    private final Type type;
    private final @Nullable Slot slot;

    private SwapPoint(Type type, @Nullable Slot slot) {
        this.type = type;
        this.slot = slot;
    }

    public static SwapPoint slot(Slot slot) {
        return new SwapPoint(Type.SLOT, slot);
    }

    public Type type() {
        return type;
    }

    public @Nullable Slot slot() {
        return slot;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SwapPoint that)) return false;
        return type == that.type && slot == that.slot;
    }

    @Override
    public int hashCode() {
        return 31 * type.hashCode() + System.identityHashCode(slot);
    }

    @Override
    public String toString() {
        return type == Type.CURSOR ? "CURSOR" : "SLOT#" + (slot != null ? slot.index : -1);
    }
}
