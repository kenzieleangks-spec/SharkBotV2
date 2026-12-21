package com.shark.bot;

import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class BotManager {
    private static NPC activeBot = null;
    private static String currentMode = "Strafe";
    private static int totemCount = 64;

    public static void spawnBot(Player player, String mode, int totems) {
        removeBot();
        currentMode = mode;
        totemCount = totems;

        NPCRegistry registry = CitizensAPI.getNPCRegistry();
        Location loc = player.getLocation().add(player.getLocation().getDirection().multiply(3));
        loc.setYaw(player.getLocation().getYaw() + 180);

        activeBot = registry.createNPC(EntityType.PLAYER, "§bBot §f[" + mode + "]");
        activeBot.spawn(loc);

        if (activeBot.getEntity() instanceof Player npcPlayer) {
            npcPlayer.getInventory().setHelmet(new ItemStack(Material.DIAMOND_HELMET));
            npcPlayer.getInventory().setChestplate(new ItemStack(Material.DIAMOND_CHESTPLATE));
            npcPlayer.getInventory().setLeggings(new ItemStack(Material.DIAMOND_LEGGINGS));
            npcPlayer.getInventory().setBoots(new ItemStack(Material.DIAMOND_BOOTS));
            npcPlayer.getInventory().setItemInMainHand(new ItemStack(Material.DIAMOND_SWORD));
            npcPlayer.getInventory().setItemInOffHand(new ItemStack(Material.TOTEM_OF_UNDYING, totems));
        }

        activeBot.setName("§bBot §f[" + mode + "]");
        activeBot.data().setPersistent(NPC.Metadata.NAMEPLATE_VISIBLE, true);
    }

    public static void removeBot() {
        if (activeBot != null) {
            activeBot.destroy();
            activeBot = null;
        }
    }

    public static String getCurrentMode() {
        return currentMode;
    }

    public static int getTotemCount() {
        return totemCount;
    }

    public static boolean hasActiveBot() {
        return activeBot != null && activeBot.isSpawned();
    }
}
