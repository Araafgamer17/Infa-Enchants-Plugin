package net.araafgamer17.infaenchants.core;

import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class CustomEnchant {
    private final NamespacedKey key;
    private final String id;
    private final String displayName;
    private final int maxLevel;

    protected CustomEnchant(JavaPlugin plugin, String id, String displayName, int maxLevel) {
        this.id = id.toLowerCase();
        this.key = new NamespacedKey(plugin, this.id);
        this.displayName = displayName;
        this.maxLevel = maxLevel;
    }

    public NamespacedKey getKey() { return key; }
    public String getId() { return id; }
    public String getDisplayName() { return displayName; }
    public int getMaxLevel() { return maxLevel; }

    public abstract boolean canApplyTo(ItemStack item);
}
