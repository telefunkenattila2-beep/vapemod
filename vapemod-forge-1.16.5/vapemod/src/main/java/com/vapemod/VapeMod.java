package com.vapemod;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(VapeMod.MODID)
public class VapeMod {
    public static final String MODID = "vapemod";

    public VapeMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModSounds.SOUNDS.register(bus);
        ModItems.ITEMS.register(bus);
    }
}
