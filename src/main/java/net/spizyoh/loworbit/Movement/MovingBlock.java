package net.spizyoh.loworbit.Movement;

import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;

public class MovingBlock extends Entity implements IEntityWithComplexSpawn {
    private BlockState blockState = Blocks.STONE.defaultBlockState();

    public MovingBlock(EntityType<?> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    public BlockState getBlockState() {
        return this.blockState;
    }
    public void setBlockState(BlockState state) {
        System.out.println("setBlockState called with: " + state);
        this.blockState = state;
    }

    @Override
    public void writeSpawnData(RegistryFriendlyByteBuf buf) {
        buf.writeVarInt(Block.getId(this.blockState));
    }


    @Override
    public void readSpawnData(RegistryFriendlyByteBuf buf) {
        this.blockState = Block.stateById(buf.readVarInt());
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {}

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        blockState = NbtUtils.readBlockState(
                this.level().holderLookup(Registries.BLOCK), tag.getCompound("BlockState")
        );
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.put("BlockState", NbtUtils.writeBlockState(blockState));
    }

    public void moveTo(double x, double y, double z) {
        super.moveTo(x, y, z);
    }


}
