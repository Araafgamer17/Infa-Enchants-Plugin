package net.araafgamer17.infaenchants.listeners;

import java.util.Map;

import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.enchantment.EnchantItemEvent;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.ItemStack;

import net.araafgamer17.infaenchants.core.CustomEnchant;
import net.araafgamer17.infaenchants.core.EnchantRegistry;
import net.araafgamer17.infaenchants.enchants.FreezingEnchant;

public final class AnvilListener implements Listener {
    private final EnchantRegistry registry;

    public AnvilListener(EnchantRegistry registry) {
        this.registry = registry;
    }

    @EventHandler
    public void onPrepareAnvil(PrepareAnvilEvent event) {
        ItemStack first = event.getInventory().getFirstItem();
        ItemStack second = event.getInventory().getSecondItem();
        if (first == null || second == null || first.isEmpty() || second.isEmpty()) return;

        CustomEnchant freezing = registry.get("freezing");
        boolean firstHasFreezing = freezing != null && registry.getLevel(first, freezing) > 0;
        boolean secondHasFreezing = freezing != null && registry.getLevel(second, freezing) > 0;

        if ((firstHasFreezing && FreezingEnchant.hasFireAspect(second))
                || (secondHasFreezing && FreezingEnchant.hasFireAspect(first))) {
            event.setResult(null);
            return;
        }

        Map<CustomEnchant, Integer> secondEnchants = registry.getActiveEnchants(second);
        if (secondEnchants.isEmpty()) return;

        ItemStack result = (event.getResult() != null && !event.getResult().isEmpty())
                ? event.getResult().clone()
                : first.clone();
        boolean changed = false;

        for (var entry : secondEnchants.entrySet()) {
            CustomEnchant enchant = entry.getKey();
            int rightLevel = entry.getValue();
            if (!enchant.canApplyTo(first)) continue;

            int leftLevel = registry.getLevel(first, enchant);
            int newLevel = (leftLevel == rightLevel)
                    ? Math.min(leftLevel + 1, enchant.getMaxLevel())
                    : Math.max(leftLevel, rightLevel);

            if (newLevel > leftLevel && registry.apply(result, enchant, newLevel)) {
                changed = true;
            }
        }

        if (changed) {
            event.setResult(result);
            event.getView().setRepairCost(Math.max(1, event.getView().getRepairCost()));
        }
    }

    @EventHandler
    public void onEnchantItem(EnchantItemEvent event) {
        ItemStack item = event.getItem();
        CustomEnchant freezing = registry.get("freezing");
        if (freezing == null || registry.getLevel(item, freezing) <= 0) return;

        event.getEnchantsToAdd().remove(Enchantment.FIRE_ASPECT);
    }
}
