package com.vapemod;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, VapeMod.MODID);

    public static final RegistryObject<SoundEvent> VAPE_INHALE = reg("vape_inhale");
    public static final RegistryObject<SoundEvent> VAPE_EXHALE = reg("vape_exhale");
    public static final RegistryObject<SoundEvent> VAPE_REFILL = reg("vape_refill");
    public static final RegistryObject<SoundEvent> CIGAR_LIGHT = reg("cigar_light");
    public static final RegistryObject<SoundEvent> CIGAR_PUFF = reg("cigar_puff");

    private static RegistryObject<SoundEvent> reg(String name) {
        return SOUNDS.register(name, () -> new SoundEvent(new ResourceLocation(VapeMod.MODID, name)));
    }
}
