package net.luckystudio.cozyhome.item.custom;

import net.luckystudio.cozyhome.block.util.interfaces.BlockTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;

import java.util.function.Consumer;

/** Block item that shows the block's own tooltip lines (blocks lost appendHoverText in 26.4). */
public class CozyBlockItem extends BlockItem {
    public CozyBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, display, tooltip, flag);
        if (this.getBlock() instanceof BlockTooltip blockTooltip) {
            blockTooltip.appendTooltip(stack, context, tooltip, flag);
        }
    }
}
