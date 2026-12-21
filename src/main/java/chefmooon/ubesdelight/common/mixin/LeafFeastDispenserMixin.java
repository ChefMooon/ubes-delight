package chefmooon.ubesdelight.common.mixin;

import chefmooon.ubesdelight.common.block.entity.dispenser.BaseLeafFeastDispenseBehavior;
import chefmooon.ubesdelight.common.block.leaf_feast.base.BaseLeafFeastBlock;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DispenserBlock.class)
public abstract class LeafFeastDispenserMixin {

    @Inject(
        method = "dispenseFrom",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/DispenserBlock;getDispenseMethods(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;)Ljava/util/List;"
        ),
        cancellable = true
    )
    private void ubesdelight$leafFeastDispense(ServerLevel level, BlockState state, BlockPos pos, CallbackInfo ci, @Local(name = "blockEntity") DispenserBlockEntity blockEntity, @Local(name = "slot") int slot, @Local(name = "source") BlockSource source, @Local(name = "itemStack") ItemStack stack) {
        BlockState target = level.getBlockState(pos.relative(state.getValue(DispenserBlock.FACING)));
        if (target.getBlock() instanceof BaseLeafFeastBlock) {
            DispenseBehavior.DispenseResult result = BaseLeafFeastDispenseBehavior.INSTANCE.execute(source, stack);
            if (result.shouldStop()) ci.cancel();
        }
    }
}
