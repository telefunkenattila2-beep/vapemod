package com.vapemod.item;

import com.vapemod.ModSounds;
import com.vapemod.SmokeHelper;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.UseAction;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.World;

public class VapeItem extends Item {
    public static final int MAX_JUICE = 120;

    public VapeItem(Properties props) {
        super(props);
    }

    public static boolean isEmpty(ItemStack s) {
        return s.getDamageValue() >= s.getMaxDamage() - 1;
    }

    public static int juiceLeft(ItemStack s) {
        return s.getMaxDamage() - 1 - s.getDamageValue();
    }

    @Override
    public ActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (isEmpty(stack) && !player.abilities.instabuild) {
            if (!world.isClientSide) {
                player.displayClientMessage(new TranslationTextComponent("message.vapemod.empty"), true);
                world.playSound(null, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.DISPENSER_FAIL, SoundCategory.PLAYERS, 0.8F, 1.4F);
            }
            return ActionResult.fail(stack);
        }
        player.startUsingItem(hand);
        if (!world.isClientSide) {
            world.playSound(null, player.getX(), player.getY(), player.getZ(),
                    ModSounds.VAPE_INHALE.get(), SoundCategory.PLAYERS, 1.0F, 1.0F);
        }
        return ActionResult.consume(stack);
    }

    @Override
    public void releaseUsing(ItemStack stack, World world, LivingEntity entity, int timeLeft) {
        int charge = getUseDuration(stack) - timeLeft;
        if (charge < 8) return;
        int power = Math.min(charge, 60);
        SmokeHelper.exhale(world, entity, power, false, ModSounds.VAPE_EXHALE.get());
        if (entity instanceof PlayerEntity) {
            PlayerEntity p = (PlayerEntity) entity;
            if (!p.abilities.instabuild && !world.isClientSide) {
                int used = 1 + power / 20;
                stack.setDamageValue(Math.min(stack.getDamageValue() + used, stack.getMaxDamage() - 1));
            }
            p.getCooldowns().addCooldown(this, 10);
        }
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 72000;
    }

    @Override
    public UseAction getUseAnimation(ItemStack stack) {
        return UseAction.DRINK;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable World world, List<ITextComponent> tooltip, ITooltipFlag flag) {
        tooltip.add(new TranslationTextComponent("tooltip.vapemod.vape").withStyle(TextFormatting.GRAY));
        tooltip.add(new StringTextComponent("Juice: " + juiceLeft(stack) + "/" + (MAX_JUICE - 1))
                .withStyle(isEmpty(stack) ? TextFormatting.RED : TextFormatting.AQUA));
        tooltip.add(new TranslationTextComponent("tooltip.vapemod.vape_refill_hint").withStyle(TextFormatting.DARK_GRAY));
    }
}
