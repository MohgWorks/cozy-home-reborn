package net.luckystudio.cozyhome.block.custom.lamps;

import net.luckystudio.cozyhome.block.util.ModBlockEntityTypes;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.Nullable;

public class LampBlockEntity extends BlockEntity {
    public float currentOffset;

    public LampBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntityTypes.LAMP_BLOCK_ENTITY, pos, state); // Pass the correct BlockEntityType here
        this.currentOffset = 0;
    }

    @Override
    protected void saveAdditional(net.minecraft.world.level.storage.ValueOutput nbt) {
        super.saveAdditional(nbt);
    }

    @Override
    protected void loadAdditional(net.minecraft.world.level.storage.ValueInput nbt) {
        super.loadAdditional(nbt);
    }



    // This Syncs the Client and Server
    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    // This Syncs the Client and Server
    @Override
    public CompoundTag getUpdateTag(net.minecraft.core.HolderGetter.Provider registryLookup) {
        return saveCustomOnly(registryLookup);
    }

    @Override
    public void removeComponentsFromTag(net.minecraft.world.level.storage.ValueOutput nbt) {
        super.removeComponentsFromTag(nbt);
    }

}
