package net.araafgamer17.infaenchants.listeners;

import net.araafgamer17.infaenchants.core.CustomEnchant;
import net.araafgamer17.infaenchants.core.EnchantRegistry;
import net.araafgamer17.infaenchants.enchants.FreezingEnchant;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public final class CombatEnchantListener implements Listener {
    private final EnchantRegistry registry;

    public CombatEnchantListener(EnchantRegistry registry) {
        this.registry = registry;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDamage(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player attacker)) return;
        if (!(event.getEntity() instanceof LivingEntity target)) return;

        ItemStack weapon = attacker.getInventory().getItemInMainHand();

        CustomEnchant withering = registry.get("withering");
        if (withering != null && withering.canApplyTo(weapon)) {
            int level = registry.getLevel(weapon, withering);
            if (level > 0) {
                int durationTicks = 60 + (level * 40); // I=5s, II=7s
                int amplifier = Math.max(0, level - 1);
                target.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, durationTicks, amplifier));
            }
        }

        CustomEnchant freezing = registry.get("freezing");
        if (freezing != null && freezing.canApplyTo(weapon)) {
            int level = registry.getLevel(weapon, freezing);
            if (level > 0) {
                int slowTicks = 40 + (level * 30); // I=3.5s, II=5s
                int amp = Math.max(0, level - 1);
                target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, slowTicks, amp));
                target.setFreezeTicks(Math.max(target.getFreezeTicks(), 140 + (level * 40)));
            }
        }
    }
}
