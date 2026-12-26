package net.araafgamer17.infaenchants.enchants;

import net.araafgamer17.infaenchants.core.CustomEnchant;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public final class WitheringEnchant extends CustomEnchant {
    public WitheringEnchant(JavaPlugin plugin) {
        super(plugin, "withering", "Withering", 2);
    }

    @Override
    public boolean canApplyTo(ItemStack item) {
        if (item == null || item.isEmpty()) return false;
        String type = item.getType().name();
        return type.endsWith("_SWORD")
                || type.endsWith("_AXE")
                || type.equals("SPEAR")
                || type.endsWith("_SPEAR");
    }
}
