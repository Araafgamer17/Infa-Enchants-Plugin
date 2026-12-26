package net.araafgamer17.infaenchants;

import net.araafgamer17.infaenchants.commands.EnchantCommand;
import net.araafgamer17.infaenchants.core.EnchantRegistry;
import net.araafgamer17.infaenchants.listeners.AnvilListener;
import net.araafgamer17.infaenchants.listeners.BlockEnchantListener;
import net.araafgamer17.infaenchants.listeners.CombatEnchantListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class InfaEnchantsPlugin extends JavaPlugin {
    private EnchantRegistry registry;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        this.registry = new EnchantRegistry(this);

        var pm = getServer().getPluginManager();
        pm.registerEvents(new BlockEnchantListener(registry), this);
        pm.registerEvents(new CombatEnchantListener(registry), this);
        pm.registerEvents(new AnvilListener(registry), this);

        var cmd = getCommand("infaenchant");
        if (cmd != null) {
            var executor = new EnchantCommand(registry);
            cmd.setExecutor(executor);
            cmd.setTabCompleter(executor);
        }
    }

    public EnchantRegistry getRegistry() {
        return registry;
    }
}
