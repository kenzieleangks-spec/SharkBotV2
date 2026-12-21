package com.shark.bot;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class BotMenuGui implements Listener {
    public static final String TITLE = "§8SharkBot Menu";

    private static String selectedMode = "Strafe";
    private static int selectedTotems = 64;

    public static void open(Player player) {
        Inventory inv = Bukkit.createInventory(null, 27, TITLE);

        // Mode cards
        inv.setItem(10, createItem(Material.ZOMBIE_HEAD, "§bStationary", "§7Diam di tempat"));
        inv.setItem(11, createItem(Material.SHIELD, "§bShield", "§7Pakai shield"));
        inv.setItem(12, createItem(Material.DIAMOND_SWORD, "§bStrafe", "§7Gerak kiri-kanan"));
        inv.setItem(13, createItem(Material.IRON_SWORD, "§bShield + Strafe", "§7Shield + gerak"));

        // Totem options
        int[] totemOptions = {1, 5, 10, 20, 40, 64};
        int slot = 19;
        for (int t : totemOptions) {
            inv.setItem(slot++, createItem(Material.TOTEM_OF_UNDYING, "§eTotem: " + t, "§7Klik untuk pilih"));
        }

        // Boots options
        inv.setItem(15, createItem(Material.DIAMOND_BOOTS, "§aProtection IV", "§7Normal knockback"));
        inv.setItem(16, createItem(Material.NETHERITE_BOOTS, "§6Double Blast IV", "§7Reduced knockback"));

        // Spawn & Remove
        inv.setItem(22, createItem(Material.EMERALD, "§a✔ Spawn Bot", "§7Spawn bot di depanmu"));
        inv.setItem(23, createItem(Material.BARRIER, "§c✖ Remove Bot", "§7Hapus bot aktif"));

        player.openInventory(inv);
    }

    private static ItemStack createItem(Material mat, String name, String lore) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            meta.setLore(Arrays.asList(lore));
            item.setItemMeta(meta);
        }
        return item;
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {
        if (!e.getView().getTitle().equals(TITLE)) return;
        e.setCancelled(true);

        if (!(e.getWhoClicked() instanceof Player player)) return;
        ItemStack clicked = e.getCurrentItem();
        if (clicked == null || !clicked.hasItemMeta()) return;

        String name = clicked.getItemMeta().getDisplayName();
        if (name.contains("Stationary")) selectedMode = "Stationary";
        else if (name.contains("Shield + Strafe")) selectedMode = "Shield+Strafe";
        else if (name.contains("Shield")) selectedMode = "Shield";
        else if (name.contains("Strafe")) selectedMode = "Strafe";

        if (name.contains("Totem:")) {
            String num = name.replaceAll("[^0-9]", "");
            selectedTotems = Integer.parseInt(num);
        }

        if (name.contains("Spawn Bot")) {
            BotManager.spawnBot(player, selectedMode, selectedTotems);
            player.sendMessage("§b[Bot] §fBot mode §e" + selectedMode + " §ftelah di-spawn! Totem: §e" + selectedTotems);
            player.closeInventory();
        }

        if (name.contains("Remove Bot")) {
            BotManager.removeBot();
            player.sendMessage("§c[Bot] §fBot aktif telah dihapus.");
            player.closeInventory();
        }
    }
}
