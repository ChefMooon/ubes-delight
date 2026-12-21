package chefmooon.ubesdelight.common.block.entity.dispenser;

import chefmooon.ubesdelight.common.block.BakingMatBlock;
import chefmooon.ubesdelight.common.block.entity.BakingMatBlockEntity;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;

public class BakingMatDispenseBehavior implements DispenseBehavior {
    public static final BakingMatDispenseBehavior INSTANCE = new BakingMatDispenseBehavior();
    public static final MapCodec<BakingMatDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

    @Override
    public DispenseResult execute(BlockSource source, ItemStack stack) {
        Level level = source.level();
        BlockPos pos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
        BlockState state = level.getBlockState(pos);
        Block block = state.getBlock();
        if (block instanceof BakingMatBlock && level.getBlockEntity(pos) instanceof BakingMatBlockEntity bakingMatBlockEntity) {
            if (!bakingMatBlockEntity.isEmpty() || state.getValue(BakingMatBlock.PROCESSING)) {
                if (bakingMatBlockEntity.processItemUsingTool(stack, null)) {
                    return DispenseResult.success(stack);
                }
            }
        }
        return DispenseResult.failure();
    }

    @Override
    public MapCodec<? extends DispenseBehavior> codec() {
        return MAP_CODEC;
    }
}
