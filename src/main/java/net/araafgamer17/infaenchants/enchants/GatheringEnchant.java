package net.araafgamer17.infaenchants.enchants;

import net.araafgamer17.infaenchants.core.CustomEnchant;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public final class GatheringEnchant extends CustomEnchant {
    public GatheringEnchant(JavaPlugin plugin) {
        super(plugin, "gathering", "Gathering", 1);
    }

    @Override
    public boolean canApplyTo(ItemStack item) {
        if (item == null || item.isEmpty()) return false;
        String type = item.getType().name();
        return type.endsWith("_PICKAXE")
                || type.endsWith("_AXE")
                || type.endsWith("_SHOVEL");
    }
}
