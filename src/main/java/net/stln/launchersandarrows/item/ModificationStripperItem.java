package net.stln.launchersandarrows.item;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.stln.launchersandarrows.item.bow.ModifiableBowItem;
import net.stln.launchersandarrows.item.component.ComponentInit;
import net.stln.launchersandarrows.item.component.ModifierComponent;

import java.util.List;

public class ModificationStripperItem extends Item {
    public ModificationStripperItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stripper = player.getItemInHand(usedHand);
        ItemStack target = player.getOffhandItem();
        if (usedHand != InteractionHand.MAIN_HAND || !player.isShiftKeyDown()
                || !(target.getItem() instanceof ModifiableBowItem)) {
            return InteractionResultHolder.pass(stripper);
        }

        ModifierComponent modifiers = target.getOrDefault(ComponentInit.MODIFIER_COMPONENT.get(), ModifierComponent.EMPTY);
        boolean hasSelfRepair = Boolean.TRUE.equals(target.get(ComponentInit.SELF_REPAIR_COMPONENT.get()));
        if (modifiers.isEmpty() && !hasSelfRepair) {
            return InteractionResultHolder.pass(stripper);
        }

        if (!level.isClientSide()) {
            target.set(ComponentInit.MODIFIER_COMPONENT, ModifierComponent.EMPTY);
            target.remove(ComponentInit.SELF_REPAIR_COMPONENT.get());
            stripper.shrink(1);
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.ITEM_BREAK, player.getSoundSource(), 1.0F, 1.0F);
        }
        return InteractionResultHolder.sidedSuccess(stripper, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents,
                                TooltipFlag tooltipFlag) {
        if(!Screen.hasShiftDown()){
            tooltipComponents.add(Component.translatable("tooltip.launchers_and_arrows.shift").withColor(0x808080));
        } else {
            tooltipComponents.add(Component.translatable("tooltip.launchers_and_arrows.modification_stripper").withColor(0x406080));
            tooltipComponents.add(Component.translatable("tooltip.launchers_and_arrows.modification_stripper_2").withColor(0x406080));
            tooltipComponents.add(Component.translatable("tooltip.launchers_and_arrows.modification_stripper_single_use").withColor(0x808080));
        }
    }
}
