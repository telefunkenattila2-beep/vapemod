package com.vapemod;

import com.vapemod.item.CigarItem;
import com.vapemod.item.CigarPackItem;
import com.vapemod.item.RefillItem;
import com.vapemod.item.VapeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, VapeMod.MODID);

    public static final ItemGroup TAB = new ItemGroup("vapemod") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ModItems.VAPE.get());
        }
    };

    public static final RegistryObject<Item> VAPE = ITEMS.register("vape",
            () -> new VapeItem(new Item.Properties().tab(TAB).durability(VapeItem.MAX_JUICE)));

    public static final RegistryObject<Item> VAPE_REFILL = ITEMS.register("vape_refill",
            () -> new RefillItem(new Item.Properties().tab(TAB).stacksTo(16)));

    public static final RegistryObject<Item> CIGAR = ITEMS.register("cigar",
            () -> new CigarItem(new Item.Properties().tab(TAB).stacksTo(64)));

    public static final RegistryObject<Item> CIGAR_PACK = ITEMS.register("cigar_pack",
            () -> new CigarPackItem(new Item.Properties().tab(TAB).stacksTo(16)));
}
