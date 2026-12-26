package net.araafgamer17.infaenchants.listeners;

import net.araafgamer17.infaenchants.core.CustomEnchant;
import net.araafgamer17.infaenchants.core.EnchantRegistry;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Map;

public final class AnvilListener implements Listener {
    private final EnchantRegistry registry;

    public AnvilListener(EnchantRegistry registry) {
        this.registry = registry;
    }

    @EventHandler
    public void onPrepareAnvil(PrepareAnvilEvent event) {
        ItemStack first = event.getInventory().getFirstItem();
        ItemStack second = event.getInventory().getSecondItem();
        if (first == null || second == null) return;

        Map<CustomEnchant, Integer> secondEnchants = registry.getActiveEnchants(second);
        if (secondEnchants.isEmpty()) return;

        ItemStack result = event.getResult() != null ? event.getResult().clone() : first.clone();
        boolean changed = false;

        for (var entry : secondEnchants.entrySet()) {
            CustomEnchant enchant = entry.getKey();
            int rightLevel = entry.getValue();
            if (!enchant.canApplyTo(first)) continue;

            int leftLevel = registry.getLevel(first, enchant);
            int newLevel = (leftLevel == rightLevel)
                    ? Math.min(leftLevel + 1, enchant.getMaxLevel())
                    : Math.max(leftLevel, rightLevel);

            if (newLevel > leftLevel) {
                registry.apply(result, enchant, newLevel);
                changed = true;
            }
        }

        if (changed) {
            event.setResult(result);
            event.getView().setRepairCost(Math.max(1, event.getView().getRepairCost()));
        }
    }
}
