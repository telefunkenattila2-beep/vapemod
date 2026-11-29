package com.vapemod.item;

import com.vapemod.ModSounds;
import com.vapemod.SmokeHelper;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.UseAction;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.World;

public class CigarItem extends Item {
    private static final int SMOKE_TIME = 100; // 5 seconds

    public CigarItem(Properties props) {
        super(props);
    }

    @Override
    public ActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getItemInHand(hand);
        player.startUsingItem(hand);
        if (!world.isClientSide) {
            world.playSound(null, player.getX(), player.getY(), player.getZ(),
                    ModSounds.CIGAR_LIGHT.get(), SoundCategory.PLAYERS, 1.0F, 1.0F);
        }
        return ActionResult.consume(stack);
    }

    @Override
    public void onUsingTick(ItemStack stack, LivingEntity entity, int count) {
        if (count % 6 == 0) SmokeHelper.wisp(entity.level, entity);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, World world, LivingEntity entity) {
        SmokeHelper.exhale(world, entity, 60, true, ModSounds.VAPE_EXHALE.get());
        if (entity instanceof PlayerEntity) {
            PlayerEntity p = (PlayerEntity) entity;
            p.getCooldowns().addCooldown(this, 20);
            if (!p.abilities.instabuild) stack.shrink(1);
        }
        return stack;
    }

    @Override
    public void releaseUsing(ItemStack stack, World world, LivingEntity entity, int timeLeft) {
        int charged = SMOKE_TIME - timeLeft;
        if (charged >= 20) {
            SmokeHelper.exhale(world, entity, Math.min(charged, 50) / 2, true, ModSounds.VAPE_EXHALE.get());
        }
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return SMOKE_TIME;
    }

    @Override
    public UseAction getUseAnimation(ItemStack stack) {
        return UseAction.DRINK;
    }

    @Override
    public SoundEvent getDrinkingSound() {
        return ModSounds.CIGAR_PUFF.get();
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable World world, List<ITextComponent> tooltip, ITooltipFlag flag) {
        tooltip.add(new TranslationTextComponent("tooltip.vapemod.cigar").withStyle(TextFormatting.GRAY));
    }
}
