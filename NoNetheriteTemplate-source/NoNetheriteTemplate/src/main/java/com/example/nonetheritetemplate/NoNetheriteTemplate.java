package com.example.nonetheritetemplate;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.RecipeChoice;
import org.bukkit.inventory.SmithingTransformRecipe;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.LinkedHashMap;
import java.util.Map;

public final class NoNetheriteTemplate extends JavaPlugin {

    private static final Map<Material, Material> UPGRADES = new LinkedHashMap<>();

    static {
        UPGRADES.put(Material.DIAMOND_SWORD, Material.NETHERITE_SWORD);
        UPGRADES.put(Material.DIAMOND_PICKAXE, Material.NETHERITE_PICKAXE);
        UPGRADES.put(Material.DIAMOND_AXE, Material.NETHERITE_AXE);
        UPGRADES.put(Material.DIAMOND_SHOVEL, Material.NETHERITE_SHOVEL);
        UPGRADES.put(Material.DIAMOND_HOE, Material.NETHERITE_HOE);
        UPGRADES.put(Material.DIAMOND_HELMET, Material.NETHERITE_HELMET);
        UPGRADES.put(Material.DIAMOND_CHESTPLATE, Material.NETHERITE_CHESTPLATE);
        UPGRADES.put(Material.DIAMOND_LEGGINGS, Material.NETHERITE_LEGGINGS);
        UPGRADES.put(Material.DIAMOND_BOOTS, Material.NETHERITE_BOOTS);
    }

    @Override
    public void onEnable() {
        int registered = 0;
        for (Map.Entry<Material, Material> entry : UPGRADES.entrySet()) {
            Material diamond = entry.getKey();
            Material netherite = entry.getValue();

            NamespacedKey key = new NamespacedKey(this, "upgrade_" + diamond.name().toLowerCase());
            SmithingTransformRecipe recipe = new SmithingTransformRecipe(
                    key,
                    new ItemStack(netherite),
                    RecipeChoice.empty(),
                    new RecipeChoice.MaterialChoice(diamond),
                    new RecipeChoice.MaterialChoice(Material.NETHERITE_INGOT),
                    true
            );

            if (getServer().addRecipe(recipe)) {
                registered++;
            } else {
                getLogger().warning("Could not register recipe for " + diamond + ". A recipe with this key may already exist.");
            }
        }
        getLogger().info("Registered " + registered + " template-free Netherite upgrade recipes.");
    }
}
