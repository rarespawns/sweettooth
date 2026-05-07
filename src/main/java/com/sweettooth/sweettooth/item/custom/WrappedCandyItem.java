package com.sweettooth.sweettooth.item.custom;

import com.sweettooth.sweettooth.SweetTooth;
import com.sweettooth.sweettooth.sound.ModSounds;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class WrappedCandyItem extends Item {
    public Item unwrapped;
    public WrappedCandyItem(Item.Properties properties, Item unwrappedItem) {
        super(properties);
        this.unwrapped = unwrappedItem;
    }



    @Override
    // Shamelessly stolen from HoneyBottleItem
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        super.finishUsingItem(stack, level, entity);

        if (entity instanceof ServerPlayer serverplayer) {
            CriteriaTriggers.CONSUME_ITEM.trigger(serverplayer, stack);
            serverplayer.awardStat(Stats.ITEM_USED.get(this));
        }

        if (entity instanceof Player player) {
            if (!player.hasInfiniteMaterials()) {
                stack.consume(1, entity);
            }
            if (stack.isEmpty()) {
                player.playSound(ModSounds.CANDY_UNWRAP.get(), 1.0f, 1.0F + (level.random.nextFloat() - level.random.nextFloat()) * 0.4F);
                return new ItemStack(unwrapped);
            }
            else if (!player.getInventory().add(new ItemStack(unwrapped))) {
                player.drop(new ItemStack(unwrapped), false);
            }

            player.playSound(ModSounds.CANDY_UNWRAP.get(), 1.0f, 1.0F + (level.random.nextFloat() - level.random.nextFloat()) * 0.4F);
        }
        else {
            entity.playSound(ModSounds.CANDY_UNWRAP.get(), 1.0f, 1.0F + (level.random.nextFloat() - level.random.nextFloat()) * 0.4F);
        }
        return stack;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 10;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return ItemUtils.startUsingInstantly(level, player, hand);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }

    // I'm gonna be so fr, I made this function earlier today, then I went to college, and now I don't remember why I have it.
    // Probably just in case I ever need to get the unwrapped item from a different class, but I don't know why I'd need that...?
    public Item getUnwrapped() {
        return this.unwrapped;
    }

}
