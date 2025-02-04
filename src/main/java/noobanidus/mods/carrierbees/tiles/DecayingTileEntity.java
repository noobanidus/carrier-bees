package noobanidus.mods.carrierbees.tiles;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.TickableBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class DecayingTileEntity extends BlockEntity implements TickableBlockEntity {
  private int decay = 35;

  public DecayingTileEntity(BlockEntityType<?> p_i48289_1_) {
    super(p_i48289_1_);
  }

  @Override
  public void tick() {
    if (level != null && !level.isClientSide && decay-- <= 0) {
      level.setBlockAndUpdate(worldPosition, Blocks.AIR.defaultBlockState());
    }
  }

  @Override
  public void load(BlockState p_230337_1_, CompoundTag p_230337_2_) {
    this.decay = p_230337_2_.getInt("decay");
    super.load(p_230337_1_, p_230337_2_);
  }

  @Override
  public CompoundTag save(CompoundTag pCompound) {
    CompoundTag result = super.save(pCompound);
    result.putInt("decay", this.decay);
    return result;
  }
}
