package net.araafgamer17.infaenchants.commands;

import net.araafgamer17.infaenchants.core.CustomEnchant;
import net.araafgamer17.infaenchants.core.EnchantRegistry;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class EnchantCommand implements CommandExecutor, TabCompleter {
    private final EnchantRegistry registry;

    public EnchantCommand(EnchantRegistry registry) {
        this.registry = registry;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command,
                             @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }
        if (args.length < 2) {
            player.sendMessage("Usage: /infaenchant <enchant> <level>");
            return true;
        }

        CustomEnchant enchant = registry.get(args[0]);
        if (enchant == null) {
            player.sendMessage("Unknown enchantment: " + args[0]);
            return true;
        }

        int level;
        try {
            level = Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            player.sendMessage("Level must be a number.");
            return true;
        }

        ItemStack item = player.getInventory().getItemInMainHand();
        if (item.isEmpty()) {
            player.sendMessage("Hold an item in your main hand first.");
            return true;
        }

        if (level > 0 && !enchant.canApplyTo(item)) {
            player.sendMessage(enchant.getDisplayName() + " cannot be applied to " + item.getType().name() + ".");
            return true;
        }

        registry.apply(item, enchant, level);
        int appliedLevel = Math.max(0, Math.min(level, enchant.getMaxLevel()));
        player.sendMessage("Applied " + enchant.getDisplayName() + " " + appliedLevel + ".");
        return true;
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command,
                                      @NotNull String label, @NotNull String[] args) {
        if (args.length == 1) {
            return registry.all().stream()
                    .map(CustomEnchant::getId)
                    .filter(id -> id.startsWith(args[0].toLowerCase()))
                    .toList();
        }
        if (args.length == 2) {
            CustomEnchant enchant = registry.get(args[0]);
            if (enchant == null) return List.of();
            return java.util.stream.IntStream.rangeClosed(1, enchant.getMaxLevel())
                    .mapToObj(String::valueOf)
                    .toList();
        }
        return List.of();
    }
}
