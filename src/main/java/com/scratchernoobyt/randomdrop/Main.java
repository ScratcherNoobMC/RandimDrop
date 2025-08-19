package com.scratchernoobyt.randomdrop;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.ChatColor;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main extends JavaPlugin implements Listener {

    private boolean enabled = true; // RandomDrop activado por defecto
    private List<Material> materialesValidos = new ArrayList<>(); // Lista de todos los items válidos
    private final Random random = new Random();

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);

        // Inicializar lista de materiales válidos solo una vez
        for (Material m : Material.values()) {
            if (m.isItem() && m != Material.AIR) {
                materialesValidos.add(m);
            }
        }

        // Registrar comando
        if (this.getCommand("randimdrop") != null) {
            this.getCommand("randimdrop").setExecutor(new RandimDropCommand(this));
        } else {
            getLogger().warning("El comando 'randimdrop' no está registrado en plugin.yml!");
        }

        getLogger().info("[RandimDrop] " + ChatColor.GREEN + "RandimDrop activado.");
    }

    @Override
    public void onDisable() {
        getLogger().info("[RandimDrop] " + ChatColor.RED + "RandimDrop desactivado.");
    }

    public boolean isEnabledFeature() {
        return enabled;
    }

    public void toggleEnabled() {
        enabled = !enabled;
    }

    // Evento para bloques
    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (!enabled) return;

        Block block = event.getBlock();
        event.setDropItems(false); // Cancelar drops normales

        // Elegir un drop random
        Material randomMaterial = materialesValidos.get(random.nextInt(materialesValidos.size()));
        ItemStack randomDrop = new ItemStack(randomMaterial);

        block.getWorld().dropItemNaturally(block.getLocation(), randomDrop);
    }

    // Evento para mobs
    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        if (!enabled) return;

        LivingEntity entity = event.getEntity();

        // Ignorar jugadores
        if (entity instanceof Player) return;

        // Cancelar drops normales
        event.getDrops().clear();

        // Elegir un drop random
        Material randomMaterial = materialesValidos.get(random.nextInt(materialesValidos.size()));
        ItemStack randomDrop = new ItemStack(randomMaterial);

        entity.getWorld().dropItemNaturally(entity.getLocation(), randomDrop);
    }
}
