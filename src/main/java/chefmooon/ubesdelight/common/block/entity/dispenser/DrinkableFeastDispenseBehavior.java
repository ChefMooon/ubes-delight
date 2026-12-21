package chefmooon.ubesdelight.common.block.entity.dispenser;

import chefmooon.ubesdelight.common.block.DrinkableFeastBlock;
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

public class DrinkableFeastDispenseBehavior implements DispenseBehavior {
    public static final DrinkableFeastDispenseBehavior INSTANCE = new DrinkableFeastDispenseBehavior();
    public static final MapCodec<DrinkableFeastDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

    @Override
    public DispenseResult execute(BlockSource source, ItemStack stack) {
        BlockPos pos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
        if (!tryAddDrinkableFeast(source.level(), stack, pos)) {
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
        return MAP_CODEC;
    }

    public static boolean tryAddDrinkableFeast(ServerLevel level, ItemStack item, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof DrinkableFeastBlock drinkableFeastBlock) {
            if (item.is(drinkableFeastBlock.servingItem.get())) {
                if (state.getValue(DrinkableFeastBlock.SERVINGS) < DrinkableFeastBlock.MAX_SERVINGS) {
                    return drinkableFeastBlock.addDrinkFromDispenser(level, pos, state);
                }
            }
        }
        return false;
    }
}
