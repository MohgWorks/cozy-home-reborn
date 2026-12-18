package net.luckystudio.cozyhome.block.custom.telescope;

import net.luckystudio.cozyhome.block.util.ModBlockEntityTypes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.Nullable;

public class TelescopeBlockEntity extends BlockEntity {
    public float yRot;
    public float xRot;
    float maxPitchAngle = 60;

    public TelescopeBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntityTypes.TELESCOPE_BLOCK_ENTITY, pos, state); // Pass the correct BlockEntityType here
        this.yRot = 0;
        this.xRot = 45;
    }

    public float getYRot() {
        return this.yRot;
    }

    public void setYRot(float yaw) {
        this.yRot = yaw;
        markUpdated();
    }

    public float getPitch() {
        return this.xRot;
    }

    public void setPitch(float pitch) {
        this.xRot = Math.clamp(pitch, -maxPitchAngle, maxPitchAngle);
        markUpdated();
    }

    @Override
    protected void saveAdditional(net.minecraft.world.level.storage.ValueOutput nbt) {
        super.saveAdditional(nbt);
        nbt.putFloat("yaw", this.yRot);
        nbt.putFloat("pitch", this.xRot);
    }

    @Override
    protected void loadAdditional(net.minecraft.world.level.storage.ValueInput nbt) {
        super.loadAdditional(nbt);
        this.yRot = nbt.getFloatOr("yaw", 0f);
        this.xRot = nbt.getFloatOr("pitch", 0f);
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
        nbt.discard("yaw");
        nbt.discard("pitch");
    }

    private void markUpdated() {
        this.setChanged();
        this.getLevel().sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), Block.UPDATE_ALL);
    }
}
