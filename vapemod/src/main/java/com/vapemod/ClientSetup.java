package com.vapemod;

import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.item.ItemModelsProperties;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

/** Switches the vape / cigar model while it is being used (glowing LED / lit ember). */
@Mod.EventBusSubscriber(modid = VapeMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            IItemPropertyGetter using = (stack, world, entity) ->
                    entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F;
            ResourceLocation key = new ResourceLocation(VapeMod.MODID, "using");
            ItemModelsProperties.register(ModItems.VAPE.get(), key, using);
            ItemModelsProperties.register(ModItems.CIGAR.get(), key, using);
        });
    }
}
