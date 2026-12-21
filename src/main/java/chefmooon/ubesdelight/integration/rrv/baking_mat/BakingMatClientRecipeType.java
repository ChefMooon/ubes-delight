package chefmooon.ubesdelight.integration.rrv.baking_mat;

import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import chefmooon.ubesdelight.common.registry.UbesDelightItems;
import chefmooon.ubesdelight.common.utility.TextUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BakingMatClientRecipeType implements ReliableClientRecipeType {
    public static final BakingMatClientRecipeType INSTANCE = new BakingMatClientRecipeType();
    @Override
    public Component getDisplayName() {
        return TextUtils.getTranslatable("rei.baking_mat");
    }

    @Override
    public int getDisplayWidth() {
        return 151;
    }

    @Override
    public int getDisplayHeight() {
        return 70;
    }

    @Override
    public @Nullable Identifier getGuiTexture() {
        return TextUtils.res("textures/gui/eiv/baking_mat.png");
    }

    @Override
    public Identifier getId() {
        return Identifier.withDefaultNamespace("baking_mat");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(UbesDelightItems.BAKING_MAT_BAMBOO.get());
    }

    @Override
    public List<ItemStack> getCraftReferences() {
        return List.of(UbesDelightItems.BAKING_MAT_BAMBOO.get().getDefaultInstance());
    }
}
