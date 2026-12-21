package chefmooon.ubesdelight.client.event;

import chefmooon.ubesdelight.client.renderer.BakingMatBlockEntityRender;
import chefmooon.ubesdelight.client.renderer.UniversalLeafFeastBlockEntityRender;
import chefmooon.ubesdelight.common.registry.UbesDelightBlockEntityTypes;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.WritableRegistry;

public class ClientSetupEvents {
    public static void onRegisterRenderers() {
        BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?,?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, UbesDelightBlockEntityTypes.BAKING_MAT_BAMBOO.get(), BakingMatBlockEntityRender::new);
        BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?,?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, UbesDelightBlockEntityTypes.UNIVERSAL_LEAF_FEAST.get(), UniversalLeafFeastBlockEntityRender::new);
    }
}
