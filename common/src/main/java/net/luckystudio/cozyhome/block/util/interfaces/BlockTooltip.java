package net.luckystudio.cozyhome.block.util.interfaces;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.function.Consumer;

/** Blocks no longer get hover text in 26.4; the block's item asks the block through this interface. */
public interface BlockTooltip {
    default void appendTooltip(ItemStack stack, Item.TooltipContext context, Consumer<Component> tooltip, TooltipFlag type) {
    }
}
