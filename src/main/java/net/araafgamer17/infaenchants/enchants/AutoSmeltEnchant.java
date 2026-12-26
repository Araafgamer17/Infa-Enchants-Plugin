package net.araafgamer17.infaenchants.enchants;

import net.araafgamer17.infaenchants.core.CustomEnchant;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public final class AutoSmeltEnchant extends CustomEnchant {
    public AutoSmeltEnchant(JavaPlugin plugin) {
        super(plugin, "autosmelt", "Auto-Smelt", 1);
    }

    @Override
    public boolean canApplyTo(ItemStack item) {
        return item.getType().name().endsWith("_PICKAXE");
    }
}
