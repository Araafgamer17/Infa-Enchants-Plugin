package net.araafgamer17.infaenchants.core;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class LoreManager {
    private static final PlainTextComponentSerializer PLAIN = PlainTextComponentSerializer.plainText();

    private LoreManager() {}

    public static void syncLore(ItemStack item, EnchantRegistry registry) {
        if (item == null || item.isEmpty()) return;

        Map<CustomEnchant, Integer> active = registry.getActiveEnchants(item);
        item.editMeta(meta -> {
            List<Component> current = meta.lore();
            List<Component> cleaned = new ArrayList<>();

            if (current != null) {
                for (Component line : current) {
                    String plain = PLAIN.serialize(line);
                    boolean isOurs = false;
                    for (CustomEnchant e : registry.all()) {
                        if (plain.startsWith(e.getDisplayName())) {
                            isOurs = true;
                            break;
                        }
                    }
                    if (!isOurs) cleaned.add(line);
                }
            }

            List<Component> updated = new ArrayList<>();
            for (var entry : active.entrySet()) {
                CustomEnchant enchant = entry.getKey();
                int level = entry.getValue();
                String text = enchant.getMaxLevel() > 1
                        ? enchant.getDisplayName() + " " + toRoman(level)
                        : enchant.getDisplayName();

                updated.add(Component.text(text, NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false));
            }
            updated.addAll(cleaned);
            meta.lore(updated.isEmpty() ? null : updated);
        });
    }

    private static String toRoman(int number) {
        return switch (number) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            case 5 -> "V";
            default -> String.valueOf(number);
        };
    }
}
