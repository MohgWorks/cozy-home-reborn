package net.luckystudio.cozyhome.block.util.interfaces;

import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/** A simple Container backed by a list of stacks. */
public interface ImplementedInventory extends Container {

    NonNullList<ItemStack> getInventoryItems();

    static ImplementedInventory of(NonNullList<ItemStack> items) {
        return new ImplementedInventory() {
            @Override
            public NonNullList<ItemStack> getInventoryItems() {
                return items;
            }
        };
    }

    static ImplementedInventory ofSize(int size) {
        return of(NonNullList.withSize(size, ItemStack.EMPTY));
    }

    @Override
    default int getContainerSize() {
        return getInventoryItems().size();
    }

    @Override
    default boolean isEmpty() {
        for (ItemStack stack : getInventoryItems()) {
            if (!stack.isEmpty()) return false;
        }
        return true;
    }

    @Override
    default ItemStack getItem(int slot) {
        return getInventoryItems().get(slot);
    }

    @Override
    default ItemStack removeItem(int slot, int count) {
        ItemStack result = ContainerHelper.removeItem(getInventoryItems(), slot, count);
        if (!result.isEmpty()) setChanged();
        return result;
    }

    @Override
    default ItemStack removeItemNoUpdate(int slot) {
        return ContainerHelper.takeItem(getInventoryItems(), slot);
    }

    @Override
    default void setItem(int slot, ItemStack stack) {
        getInventoryItems().set(slot, stack);
        if (stack.getCount() > stack.getMaxStackSize()) stack.setCount(stack.getMaxStackSize());
    }

    @Override
    default void clearContent() {
        getInventoryItems().clear();
    }

    @Override
    default void setChanged() {
    }

    @Override
    default boolean stillValid(Player player) {
        return true;
    }
}
