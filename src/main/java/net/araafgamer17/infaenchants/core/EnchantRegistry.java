package net.araafgamer17.infaenchants.core;

import net.araafgamer17.infaenchants.InfaEnchantsPlugin;
import net.araafgamer17.infaenchants.enchants.AutoSmeltEnchant;
import net.araafgamer17.infaenchants.enchants.GatheringEnchant;
import net.araafgamer17.infaenchants.enchants.WitheringEnchant;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

import java.util.*;

public final class EnchantRegistry {
    private final Map<String, CustomEnchant> enchants = new LinkedHashMap<>();

    public EnchantRegistry(InfaEnchantsPlugin plugin) {
        register(new GatheringEnchant(plugin));
        register(new AutoSmeltEnchant(plugin));
        register(new WitheringEnchant(plugin));
    }

    private void register(CustomEnchant enchant) {
        enchants.put(enchant.getId(), enchant);
    }

    public CustomEnchant get(String id) {
        if (id == null) return null;
        return enchants.get(id.toLowerCase(Locale.ROOT));
    }

    public Collection<CustomEnchant> all() {
        return Collections.unmodifiableCollection(enchants.values());
    }

    public int getLevel(ItemStack item, CustomEnchant enchant) {
        if (enchant == null || item == null || item.isEmpty() || !item.hasItemMeta()) return 0;
        var pdc = item.getItemMeta().getPersistentDataContainer();
        return pdc.getOrDefault(enchant.getKey(), PersistentDataType.INTEGER, 0);
    }

    public void apply(ItemStack item, CustomEnchant enchant, int level) {
        if (enchant == null || item == null || item.isEmpty()) return;
        int clamped = Math.max(0, Math.min(level, enchant.getMaxLevel()));
        item.editMeta(meta -> {
            var pdc = meta.getPersistentDataContainer();
            if (clamped == 0) {
                pdc.remove(enchant.getKey());
            } else {
                pdc.set(enchant.getKey(), PersistentDataType.INTEGER, clamped);
            }
        });
        LoreManager.syncLore(item, this);

        boolean hasCustomEnchants = !getActiveEnchants(item).isEmpty();
        item.editMeta(meta -> meta.setEnchantmentGlintOverride(hasCustomEnchants ? true : null));
    }

    public Map<CustomEnchant, Integer> getActiveEnchants(ItemStack item) {
        Map<CustomEnchant, Integer> active = new LinkedHashMap<>();
        if (item == null || item.isEmpty() || !item.hasItemMeta()) return active;
        for (CustomEnchant enchant : enchants.values()) {
            int lvl = getLevel(item, enchant);
            if (lvl > 0) active.put(enchant, lvl);
        }
        return active;
    }
}
