package chefmooon.ubesdelight.common.registry;

import chefmooon.ubesdelight.common.block.entity.dispenser.BakingMatDispenseBehavior;
import chefmooon.ubesdelight.common.block.entity.dispenser.DrinkableFeastDispenseBehavior;
import chefmooon.ubesdelight.common.utility.TextUtils;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.List;

public class UDDispenseBehaviors {
    public static final ResourceKey<List<DispenseBehavior>> DRINKABLE_FEAST = registerDispenseBehavior("drinkable_feast", DrinkableFeastDispenseBehavior.MAP_CODEC);
    public static final ResourceKey<List<DispenseBehavior>> BAKING_MAT = registerDispenseBehavior("baking_mat", BakingMatDispenseBehavior.MAP_CODEC);

    private static ResourceKey<List<DispenseBehavior>> registerDispenseBehavior(String path, MapCodec<? extends DispenseBehavior> codec) {
        Identifier id = TextUtils.res(path);
        Registry.register(BuiltInRegistries.DISPENSE_BEHAVIOR_TYPE, id, codec);
        return ResourceKey.create(Registries.DISPENSE_BEHAVIOR, id);
    }

    public static void register() {
    }
}
