package chefmooon.ubesdelight.common.block.entity.dispenser;

import chefmooon.ubesdelight.common.block.leaf_feast.base.BaseLeafFeastBlock;
import chefmooon.ubesdelight.common.block.leaf_feast.base.LargeLeafFeastBlock;
import chefmooon.ubesdelight.common.block.leaf_feast.base.SimpleLeafFeastBlock;
import chefmooon.ubesdelight.common.core.LeafFeastTypes;
import chefmooon.ubesdelight.common.utility.ItemStackUtil;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DropItemDispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;

public class BaseLeafFeastDispenseBehavior implements DispenseBehavior {
    public static final BaseLeafFeastDispenseBehavior INSTANCE = new BaseLeafFeastDispenseBehavior();

    @Override
    public DispenseResult execute(BlockSource source, ItemStack stack) {
        BlockPos pos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
        if (!tryAddServing(source.level(), stack, pos)) {
            return DispenseResult.failure();
        }
        ItemStack remainder = ItemStackUtil.getContainer(stack);
        stack.shrink(1);
        if (!remainder.isEmpty()) {
            DropItemDispenseBehavior.spawnItem(source, remainder);
        }
        return DispenseResult.success(stack);
    }

    @Override
    public MapCodec<? extends DispenseBehavior> codec() {
        return MapCodec.unit(INSTANCE);
    }

    public static boolean tryAddServing(ServerLevel level, ItemStack item, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof SimpleLeafFeastBlock simpleLeafFeastBlock) {
            if (item.is(simpleLeafFeastBlock.servingItem.get())) {
                int servings = state.getValue(SimpleLeafFeastBlock.SERVINGS);
                LeafFeastTypes leafFeastType = state.getValue(BaseLeafFeastBlock.LEAF_FEAST_TYPE);
                if (leafFeastType == LeafFeastTypes.TIP || leafFeastType == LeafFeastTypes.END) {
                    if (servings < SimpleLeafFeastBlock.MAX_SERVINGS / 2) {
                        return simpleLeafFeastBlock.addItemFromDispenser(item, level, pos, state);
                    }
                } else {
                    if (servings < SimpleLeafFeastBlock.MAX_SERVINGS) {
                        return simpleLeafFeastBlock.addItemFromDispenser(item, level, pos, state);
                    }
                }
            }
        } else if (state.getBlock() instanceof LargeLeafFeastBlock largeLeafFeastBlock) {
            return largeLeafFeastBlock.addItemFromDispenser(item, level, pos, state);
        } else if (state.getBlock() instanceof BaseLeafFeastBlock baseLeafFeastBlock) {
            return baseLeafFeastBlock.addItemFromDispenser(item, level, pos, state);
        }

        return false;
    }
}
