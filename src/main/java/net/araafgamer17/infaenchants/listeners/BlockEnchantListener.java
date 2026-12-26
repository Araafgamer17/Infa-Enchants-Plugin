package net.araafgamer17.infaenchants.listeners;

import net.araafgamer17.infaenchants.core.CustomEnchant;
import net.araafgamer17.infaenchants.core.EnchantRegistry;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Collection;
import java.util.Map;

public final class BlockEnchantListener implements Listener {
    private static final Map<Material, Material> SMELT_MAP = Map.of(
            Material.IRON_ORE, Material.IRON_INGOT,
            Material.DEEPSLATE_IRON_ORE, Material.IRON_INGOT,
            Material.GOLD_ORE, Material.GOLD_INGOT,
            Material.DEEPSLATE_GOLD_ORE, Material.GOLD_INGOT,
            Material.COPPER_ORE, Material.COPPER_INGOT,
            Material.DEEPSLATE_COPPER_ORE, Material.COPPER_INGOT
    );

    private final EnchantRegistry registry;

    public BlockEnchantListener(EnchantRegistry registry) {
        this.registry = registry;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        if (player.getGameMode() == GameMode.CREATIVE) return;

        ItemStack tool = player.getInventory().getItemInMainHand();
        CustomEnchant gathering = registry.get("gathering");
        CustomEnchant autoSmelt = registry.get("autosmelt");

        boolean hasGathering = gathering != null && gathering.canApplyTo(tool) && registry.getLevel(tool, gathering) > 0;
        boolean hasSmelt = autoSmelt != null && autoSmelt.canApplyTo(tool) && registry.getLevel(tool, autoSmelt) > 0;

        if (!hasGathering && !hasSmelt) return;

        Block block = event.getBlock();
        Collection<ItemStack> drops = block.getDrops(tool, player);
        event.setDropItems(false);

        for (ItemStack drop : drops) {
            ItemStack result = drop;
            if (hasSmelt && SMELT_MAP.containsKey(block.getType())) {
                result = new ItemStack(SMELT_MAP.get(block.getType()), drop.getAmount());
            }

            if (hasGathering) {
                Map<Integer, ItemStack> overflow = player.getInventory().addItem(result);
                overflow.values().forEach(item ->
                        block.getWorld().dropItemNaturally(player.getLocation(), item));
            } else {
                block.getWorld().dropItemNaturally(block.getLocation(), result);
            }
        }
    }
}
