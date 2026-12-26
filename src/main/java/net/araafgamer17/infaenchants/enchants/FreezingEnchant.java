package net.araafgamer17.infaenchants.enchants;

import net.araafgamer17.infaenchants.core.CustomEnchant;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.plugin.java.JavaPlugin;

public final class FreezingEnchant extends CustomEnchant {
    public FreezingEnchant(JavaPlugin plugin) {
        super(plugin, "freezing", "Freezing", 2);
    }

    public static boolean hasFireAspect(ItemStack item) {
        if (item == null || item.isEmpty()) return false;
        if (item.getEnchantmentLevel(Enchantment.FIRE_ASPECT) > 0) return true;
        if (item.hasItemMeta() && item.getItemMeta() instanceof EnchantmentStorageMeta storage) {
            return storage.hasStoredEnchant(Enchantment.FIRE_ASPECT);
        }
        return false;
    }

    @Override
    public boolean canApplyTo(ItemStack item) {
        if (item == null || item.isEmpty()) return false;
        if (!item.getType().name().endsWith("_SWORD")) return false;
        return !hasFireAspect(item);
    }
}
