package com.vapemod.item;

import com.vapemod.ModItems;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.World;

public class CigarPackItem extends Item {
    public static final int CIGARS_PER_PACK = 10;

    public CigarPackItem(Properties props) {
        super(props);
    }

    @Override
    public ActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack pack = player.getItemInHand(hand);
        if (!world.isClientSide) {
            pack.shrink(1);
            ItemStack cigars = new ItemStack(ModItems.CIGAR.get(), CIGARS_PER_PACK);
            if (!player.addItem(cigars)) {
                player.drop(cigars, false);
            }
            world.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.ITEM_PICKUP, SoundCategory.PLAYERS, 0.8F, 1.0F);
        }
        return ActionResult.sidedSuccess(pack, world.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable World world, List<ITextComponent> tooltip, ITooltipFlag flag) {
        tooltip.add(new TranslationTextComponent("tooltip.vapemod.cigar_pack").withStyle(TextFormatting.GRAY));
    }
}
