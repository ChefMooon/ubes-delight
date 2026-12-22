package com.chefmooon.ubesdelight.data.fabric.recipe;

import com.chefmooon.ubesdelight.common.registry.fabric.UbesDelightItemsImpl;
import com.chefmooon.ubesdelight.common.tag.CommonTags;
import com.chefmooon.ubesdelight.common.utility.TextUtils;
import com.chefmooon.ubesdelight.data.fabric.builder.BakingMatRecipeJsonBuilder;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import vectorwing.farmersdelight.common.registry.ModItems;

import static com.chefmooon.ubesdelight.common.utility.fabric.RecipeUtil.nonNullList;

public class BakingMatRecipes {
    private static final Item WHEAT_DOUGH = ModItems.WHEAT_DOUGH.get();
    private static final Item RAW_PASTA = ModItems.RAW_PASTA.get();
    private static final Item SWEET_BERRY_COOKIE = ModItems.SWEET_BERRY_COOKIE.get();
    private static final Item HONEY_COOKIE = ModItems.HONEY_COOKIE.get();
    private static final Item PIE_CRUST = ModItems.PIE_CRUST.get();
    private static final Item APPLE_PIE = ModItems.APPLE_PIE.get();
    private static final Item SWEET_BERRY_CHEESECAKE = ModItems.SWEET_BERRY_CHEESECAKE.get();
    private static final Item CHOCOLATE_PIE = ModItems.CHOCOLATE_PIE.get();

    public static void register(RecipeOutput exporter) {
        registerAll(exporter);

    }

    private static void registerAll(RecipeOutput exporter) {
        // Ube's Delight Recipe's
        // Ginger Cookie
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_CROPS_GINGER), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.COOKIE_GINGER, 8
                )
                .addOutput(UbesDelightItemsImpl.COOKIE_GINGER, 4, 0.25f)
                .save(exporter, recipeName(UbesDelightItemsImpl.COOKIE_GINGER));

        // Ube Cookie
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_CROPS_UBE), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.COOKIE_UBE, 8
                )
                .addOutput(UbesDelightItemsImpl.COOKIE_UBE, 4, 0.25f)
                .save(exporter, recipeName(UbesDelightItemsImpl.COOKIE_UBE));

        // Ube Cake
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_EGGS), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK),
                                Ingredient.of(ConventionalItemTags.MILK_DRINKS), Ingredient.of(CommonTags.C_CROPS_UBE), Ingredient.of(ConventionalItemTags.MILK_DRINKS),
                                Ingredient.of(ConventionalItemTags.MILK_DRINKS), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.UBE_CAKE
                )
                .addOutput(UbesDelightItemsImpl.UBE_CAKE, 1, 0.5f)
                .save(exporter, recipeName(UbesDelightItemsImpl.UBE_CAKE));

        // Polvorone
        BakingMatRecipeJsonBuilder.create(
                        nonNullList(Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE), Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE),
                                Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE), Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE)),
                        nonNullList(Ingredient.of(UbesDelightItemsImpl.POLVORONE_STAGE0),
                                Ingredient.of(UbesDelightItemsImpl.POLVORONE_STAGE1),
                                Ingredient.of(UbesDelightItemsImpl.POLVORONE_STAGE2)),
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.POLVORONE, 4
                )
                .addOutput(UbesDelightItemsImpl.POLVORONE, 2, 0.25f)
                .save(exporter, recipeName(UbesDelightItemsImpl.POLVORONE));

        // Polvorone Pinipig
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE_PINIPIG), Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE_PINIPIG),
                                Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE_PINIPIG), Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE_PINIPIG)),
                        nonNullList(Ingredient.of(UbesDelightItemsImpl.POLVORONE_PINIPIG_STAGE0),
                                Ingredient.of(UbesDelightItemsImpl.POLVORONE_PINIPIG_STAGE1),
                                Ingredient.of(UbesDelightItemsImpl.POLVORONE_PINIPIG_STAGE2)),
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.POLVORONE_PINIPIG, 4
                )
                .addOutput(UbesDelightItemsImpl.POLVORONE_PINIPIG, 2, 0.25f)
                .save(exporter, recipeName(UbesDelightItemsImpl.POLVORONE_PINIPIG));

        // Polvorone Ube
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE_UBE), Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE_UBE),
                                Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE_UBE), Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE_UBE)),
                        nonNullList(Ingredient.of(UbesDelightItemsImpl.POLVORONE_UBE_STAGE0),
                                Ingredient.of(UbesDelightItemsImpl.POLVORONE_UBE_STAGE1),
                                Ingredient.of(UbesDelightItemsImpl.POLVORONE_UBE_STAGE2)),
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.POLVORONE_UBE, 4
                )
                .addOutput(UbesDelightItemsImpl.POLVORONE_UBE, 2, 0.25f)
                .save(exporter, recipeName(UbesDelightItemsImpl.POLVORONE_UBE));

        // Polvorone CC
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE_CC), Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE_CC),
                                Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE_CC), Ingredient.of(UbesDelightItemsImpl.RAW_POLVORONE_CC)),
                        nonNullList(Ingredient.of(UbesDelightItemsImpl.POLVORONE_CC_STAGE0),
                                Ingredient.of(UbesDelightItemsImpl.POLVORONE_CC_STAGE1),
                                Ingredient.of(UbesDelightItemsImpl.POLVORONE_CC_STAGE2)),
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.POLVORONE_CC, 4
                )
                .addOutput(UbesDelightItemsImpl.POLVORONE_CC, 2, 0.25f)
                .save(exporter, recipeName(UbesDelightItemsImpl.POLVORONE_CC));

        // Pandesal
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_FOODS_DOUGH), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK), Ingredient.of(Items.BREAD)),
                        nonNullList(Ingredient.of(UbesDelightItemsImpl.PANDESAL_STAGE0),
                                Ingredient.of(UbesDelightItemsImpl.PANDESAL_STAGE1),
                                Ingredient.of(UbesDelightItemsImpl.PANDESAL_STAGE2)),
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.PANDESAL_RAW, 4
                )
                .addOutput(UbesDelightItemsImpl.PANDESAL_RAW, 2, 0.25f)
                .save(exporter, recipeName(UbesDelightItemsImpl.PANDESAL_RAW));

        // Pandesal Ube
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_FOODS_DOUGH), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK), Ingredient.of(Items.BREAD), Ingredient.of(CommonTags.C_CROPS_UBE)),
                        nonNullList(Ingredient.of(UbesDelightItemsImpl.PANDESAL_UBE_STAGE0),
                                Ingredient.of(UbesDelightItemsImpl.PANDESAL_UBE_STAGE1),
                                Ingredient.of(UbesDelightItemsImpl.PANDESAL_UBE_STAGE2)),
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.PANDESAL_UBE_RAW, 4
                )
                .addOutput(UbesDelightItemsImpl.PANDESAL_UBE_RAW, 2, 0.25f)
                .save(exporter, recipeName(UbesDelightItemsImpl.PANDESAL_UBE_RAW));

        // Ensaymada
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_FOODS_DOUGH), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK), Ingredient.of(ConventionalItemTags.MILK_DRINKS)),
                        nonNullList(Ingredient.of(UbesDelightItemsImpl.ENSAYMADA_STAGE0),
                                Ingredient.of(UbesDelightItemsImpl.ENSAYMADA_STAGE1),
                                Ingredient.of(UbesDelightItemsImpl.ENSAYMADA_STAGE2),
                                Ingredient.of(UbesDelightItemsImpl.ENSAYMADA_STAGE3)),
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.ENSAYMADA_RAW, 2
                )
                .addOutput(UbesDelightItemsImpl.ENSAYMADA_RAW, 1, 0.25f)
                .save(exporter, recipeName(UbesDelightItemsImpl.ENSAYMADA_RAW));

        // Ensaymada Ube
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_FOODS_DOUGH), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK), Ingredient.of(ConventionalItemTags.MILK_DRINKS), Ingredient.of(CommonTags.C_CROPS_UBE)),
                        nonNullList(Ingredient.of(UbesDelightItemsImpl.ENSAYMADA_UBE_STAGE0),
                                Ingredient.of(UbesDelightItemsImpl.ENSAYMADA_UBE_STAGE1),
                                Ingredient.of(UbesDelightItemsImpl.ENSAYMADA_UBE_STAGE2),
                                Ingredient.of(UbesDelightItemsImpl.ENSAYMADA_UBE_STAGE3)),
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.ENSAYMADA_UBE_RAW, 2
                )
                .addOutput(UbesDelightItemsImpl.ENSAYMADA_UBE_RAW, 1, 0.25f)
                .save(exporter, recipeName(UbesDelightItemsImpl.ENSAYMADA_UBE_RAW));

        // Hopia
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_FOODS_DOUGH), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK), Ingredient.of(Items.COCOA_BEANS)),
                        nonNullList(Ingredient.of(UbesDelightItemsImpl.HOPIA_MUNGGO_STAGE0),
                                Ingredient.of(UbesDelightItemsImpl.HOPIA_MUNGGO_STAGE1),
                                Ingredient.of(UbesDelightItemsImpl.HOPIA_MUNGGO_STAGE2)),
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.HOPIA_MUNGGO_RAW, 2
                )
                .addOutput(UbesDelightItemsImpl.HOPIA_MUNGGO_RAW, 1, 0.25f)
                .save(exporter, recipeName(UbesDelightItemsImpl.HOPIA_MUNGGO_RAW));

        // Hopia Ube
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_FOODS_DOUGH), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK), Ingredient.of(CommonTags.C_CROPS_UBE)),
                        nonNullList(Ingredient.of(UbesDelightItemsImpl.HOPIA_UBE_STAGE0),
                                Ingredient.of(UbesDelightItemsImpl.HOPIA_UBE_STAGE1),
                                Ingredient.of(UbesDelightItemsImpl.HOPIA_UBE_STAGE2)),
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        UbesDelightItemsImpl.HOPIA_UBE_RAW, 2
                )
                .addOutput(UbesDelightItemsImpl.HOPIA_UBE_RAW, 1, 0.25f)
                .save(exporter, recipeName(UbesDelightItemsImpl.HOPIA_UBE_RAW));

        // Vanilla Recipe's
        // Bread
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        Items.BREAD
                )
                .addOutput(Items.BREAD, 1, 0.2f)
                .save(exporter, recipeName(Items.BREAD));

        // Cookie
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(Items.COCOA_BEANS), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        Items.COOKIE, 8
                )
                .addOutput(Items.COOKIE, 4, 0.25f)
                .save(exporter, recipeName(Items.COOKIE) + suffix());

        // Pumpkin Pie
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(Items.PUMPKIN), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK), Ingredient.of(CommonTags.C_EGGS)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        Items.PUMPKIN_PIE
                )
                .addOutput(Items.PUMPKIN_PIE, 1, 0.25f)
                .save(exporter, TextUtils.res(formatVanillaItem(Items.PUMPKIN_PIE) + suffix()));

        // Cake
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_EGGS), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK),
                                Ingredient.of(ConventionalItemTags.MILK_DRINKS), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(ConventionalItemTags.MILK_DRINKS),
                                Ingredient.of(ConventionalItemTags.MILK_DRINKS), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        Items.CAKE
                )
                .addOutput(Items.CAKE, 1, 0.5f)
                .save(exporter, TextUtils.res(formatVanillaItem(Items.CAKE) + suffix()));

        // Farmer's Delight Recipe's

        // Wheat Dough (Egg)
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_EGGS), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        WHEAT_DOUGH, 3
                )
                .addOutput(WHEAT_DOUGH, 1, 0.25f)
                .save(exporter, TextUtils.res(formatFDItem(WHEAT_DOUGH) + "_from_" + RecipeProvider.getItemName(Items.EGG) + suffix()));

        // Wheat Dough (Water Bucket)
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(Items.WATER_BUCKET), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        WHEAT_DOUGH, 3
                )
                .addOutput(WHEAT_DOUGH, 1, 0.25f)
                .save(exporter, TextUtils.res(formatFDItem(WHEAT_DOUGH) + "_from_" + RecipeProvider.getItemName(Items.WATER_BUCKET) + suffix()));

        // Raw Pasta (Egg)
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_EGGS), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        RAW_PASTA
                )
                .addOutput(RAW_PASTA, 1, 0.2f)
                .save(exporter, TextUtils.res(formatFDItem(RAW_PASTA) + "_from_" + RecipeProvider.getItemName(Items.EGG) + suffix()));

        // Raw Pasta (Water Bucket)
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(Items.WATER_BUCKET), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT),
                                Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        RAW_PASTA, 2
                )
                .addOutput(RAW_PASTA, 1, 0.2f)
                .save(exporter, TextUtils.res(formatFDItem(RAW_PASTA) + "_from_" + RecipeProvider.getItemName(Items.WATER_BUCKET) + suffix()));

        // Sweet Berry Cookie
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(Items.SWEET_BERRIES), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        SWEET_BERRY_COOKIE, 8
                )
                .addOutput(SWEET_BERRY_COOKIE, 4, 0.25f)
                .save(exporter, TextUtils.res(formatFDItem(SWEET_BERRY_COOKIE) + suffix()));

        //Honey Cookie
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(Items.HONEY_BOTTLE), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        HONEY_COOKIE, 8
                )
                .addOutput(HONEY_COOKIE, 4, 0.25f)
                .save(exporter, TextUtils.res(formatFDItem(HONEY_COOKIE) + suffix()));

        //Pie Crust
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(ConventionalItemTags.MILK_DRINKS)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        PIE_CRUST
                )
                .addOutput(PIE_CRUST, 1, 0.25f)
                .save(exporter, TextUtils.res(formatFDItem(PIE_CRUST) + suffix()));

        //Apple Pie
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(Items.APPLE), Ingredient.of(Items.APPLE), Ingredient.of(Items.APPLE),
                                Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(PIE_CRUST), Ingredient.of(CommonTags.C_CROPS_WHEAT),
                                Ingredient.of(CommonTags.C_CROPS_WHEAT), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        APPLE_PIE
                )
                .addOutput(APPLE_PIE, 1, 0.5f)
                .save(exporter, TextUtils.res(formatFDItem(APPLE_PIE) + suffix()));

        //Sweet Berry Cheesecake
        BakingMatRecipeJsonBuilder.create(
                        nonNullList(Ingredient.of(Items.SWEET_BERRIES), Ingredient.of(Items.SWEET_BERRIES), Ingredient.of(Items.SWEET_BERRIES),
                                Ingredient.of(Items.SWEET_BERRIES), Ingredient.of(PIE_CRUST), Ingredient.of(Items.SWEET_BERRIES),
                                Ingredient.of(Items.SWEET_BERRIES), Ingredient.of(ConventionalItemTags.MILK_DRINKS), Ingredient.of(ConventionalItemTags.MILK_DRINKS)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        SWEET_BERRY_CHEESECAKE
                )
                .addOutput(SWEET_BERRY_CHEESECAKE, 1, 0.5f)
                .save(exporter, TextUtils.res(formatFDItem(SWEET_BERRY_CHEESECAKE) + suffix()));

        //Chocolate Pie
        BakingMatRecipeJsonBuilder.create(
                nonNullList(Ingredient.of(ConventionalItemTags.MILK_DRINKS), Ingredient.of(ConventionalItemTags.MILK_DRINKS), Ingredient.of(ConventionalItemTags.MILK_DRINKS),
                                Ingredient.of(Items.COCOA_BEANS), Ingredient.of(PIE_CRUST), Ingredient.of(Items.COCOA_BEANS),
                                Ingredient.of(Items.COCOA_BEANS), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK), Ingredient.of(CommonTags.C_TEA_INGREDIENTS_SWEET_WEAK)),
                        null,
                        Ingredient.of(CommonTags.C_TOOLS_ROLLING_PIN),
                        CHOCOLATE_PIE
                )
                .addOutput(CHOCOLATE_PIE, 1, 0.5f)
                .save(exporter, TextUtils.res(formatFDItem(CHOCOLATE_PIE) + suffix()));
    }

    private static String formatVanillaItem(Item item) {
        return item.getDescriptionId().replace("block.minecraft.", "").replace("item.minecraft.", "");
    }

    private static String formatFDItem(Item item) {
        return item.getDescriptionId().replace("block.farmersdelight.", "").replace("item.farmersdelight.", "");
    }

    private static ResourceLocation recipeName(Item item) {
        return suffix(RecipeProvider.getItemName(item));
    }

    private static ResourceLocation suffix(String string) {
        return TextUtils.res(string + suffix());
    }

    private static String suffix() {
        return "_from_baking_mat";
    }
}
