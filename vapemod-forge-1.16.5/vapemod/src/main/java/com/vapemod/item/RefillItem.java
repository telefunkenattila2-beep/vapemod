package com.vapemod.item;

import com.vapemod.ModSounds;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.World;

public class RefillItem extends Item {
    public RefillItem(Properties props) {
        super(props);
    }

    @Override
    public ActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack refill = player.getItemInHand(hand);
        Hand other = hand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
        ItemStack vape = player.getItemInHand(other);

        if (vape.getItem() instanceof VapeItem && vape.getDamageValue() > 0) {
            if (!world.isClientSide) {
                vape.setDamageValue(0);
                if (!player.abilities.instabuild) refill.shrink(1);
                world.playSound(null, player.getX(), player.getY(), player.getZ(),
                        ModSounds.VAPE_REFILL.get(), SoundCategory.PLAYERS, 1.0F, 1.0F);
                player.displayClientMessage(new TranslationTextComponent("message.vapemod.refilled"), true);
            }
            return ActionResult.sidedSuccess(refill, world.isClientSide);
        }

        if (!world.isClientSide) {
            player.displayClientMessage(new TranslationTextComponent(
                    vape.getItem() instanceof VapeItem ? "message.vapemod.full" : "message.vapemod.need_vape"), true);
        }
        return ActionResult.fail(refill);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable World world, List<ITextComponent> tooltip, ITooltipFlag flag) {
        tooltip.add(new TranslationTextComponent("tooltip.vapemod.refill").withStyle(TextFormatting.GRAY));
    }
}
