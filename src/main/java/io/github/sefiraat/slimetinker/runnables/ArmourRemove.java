package io.github.sefiraat.slimetinker.runnables;

import io.github.sefiraat.slimetinker.SlimeTinker;
import io.github.sefiraat.slimetinker.utils.ItemUtils;
import io.github.sefiraat.slimetinker.utils.ThemeUtils;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.scheduler.BukkitRunnable;

import javax.annotation.Nonnull;
import java.util.Map;

public class ArmourRemove extends BukkitRunnable {

    @Override
    public void run() {
        for (Player player : SlimeTinker.getInstance().getServer().getOnlinePlayers()) {

            ItemStack helmet = player.getInventory().getHelmet();
            ItemStack chestplate = player.getInventory().getChestplate();
            ItemStack leggings = player.getInventory().getLeggings();
            ItemStack boots = player.getInventory().getBoots();

            if (ItemUtils.isArmour(helmet) && ItemUtils.isTinkersBroken(helmet) && ItemUtils.doesUnequipWhenBroken(helmet)) {
                unequip(player, EquipmentSlot.HEAD, helmet);
            }
            if (ItemUtils.isArmour(chestplate) && ItemUtils.isTinkersBroken(chestplate) && ItemUtils.doesUnequipWhenBroken(chestplate)) {
                unequip(player, EquipmentSlot.CHEST, chestplate);
            }
            if (ItemUtils.isArmour(leggings) && ItemUtils.isTinkersBroken(leggings) && ItemUtils.doesUnequipWhenBroken(leggings)) {
                unequip(player, EquipmentSlot.LEGS, leggings);
            }
            if (ItemUtils.isArmour(boots) && ItemUtils.isTinkersBroken(boots) && ItemUtils.doesUnequipWhenBroken(boots)) {
                unequip(player, EquipmentSlot.FEET, boots);
            }

        }
    }

    private void unequip(@Nonnull Player player, @Nonnull EquipmentSlot slot, @Nonnull ItemStack itemStack) {
        PlayerInventory i = player.getInventory();
        ItemStack newItem = itemStack.clone();
        // Clear the armour slot through the inventory API and confirm it is empty before
        // handing out the copy, so one broken piece can never end up as two.
        i.setItem(slot, null);
        ItemStack remaining = i.getItem(slot);
        if (remaining != null && !remaining.getType().isAir()) {
            return;
        }
        Map<Integer, ItemStack> leftover = i.addItem(newItem);
        if (leftover.isEmpty()) {
            player.sendMessage(ThemeUtils.WARNING + "你的某件防具已损坏! 它已自动卸到你的物品栏中.");
        } else {
            for (ItemStack drop : leftover.values()) {
                player.getWorld().dropItemNaturally(player.getLocation(), drop);
            }
            player.sendMessage(ThemeUtils.WARNING + "你的某件防具已损坏! 你的物品栏已满,它掉在地上了.");
        }
    }
}
