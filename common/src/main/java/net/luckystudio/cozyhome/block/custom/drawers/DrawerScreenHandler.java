package net.luckystudio.cozyhome.block.custom.drawers;

import net.luckystudio.cozyhome.screen.ModMenuTypes;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class DrawerScreenHandler extends AbstractContainerMenu {
    private final Container inventory;

    public DrawerScreenHandler(int syncId, Inventory playerInventory) {
        this(syncId, playerInventory, new SimpleContainer(9));
    }

    public DrawerScreenHandler(int syncId, Inventory playerInventory, Container inventory) {
        super(ModMenuTypes.DRAWER, syncId);
        checkContainerSize(inventory, 9);
        this.inventory = inventory;
        inventory.startOpen(playerInventory.player);
        for (int l = 0; l < 9; ++l) {
            this.addSlot(new Slot(inventory, l, 8 + l * 18, 53, Slot.Section.CONTAINER));
        }
        this.addStandardInventorySlots(playerInventory, 8, 84);
    }

    @Override
    public boolean stillValid(Player player) {
        return this.inventory.stillValid(player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int invSlot) {
        ItemStack newStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(invSlot);
        if (slot.hasItem()) {
            ItemStack originalStack = slot.getItem();
            newStack = originalStack.copy();
            int size = this.inventory.getContainerSize();
            if (invSlot < size) {
                if (!this.moveItemStackTo(originalStack, size, this.slots.size(), true)) return ItemStack.EMPTY;
            } else if (!this.moveItemStackTo(originalStack, 0, size, false)) {
                return ItemStack.EMPTY;
            }
            if (originalStack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
            else slot.setChanged();
        }
        return newStack;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        this.inventory.stopOpen(player);
    }

    public Container getInventory() {
        return this.inventory;
    }
}
