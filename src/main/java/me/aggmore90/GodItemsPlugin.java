package me.aggmore90;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

public class GodItemsPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        addToolRecipe("god_sword", makeWeapon(Material.NETHERITE_SWORD, "§c§lGOD NETHERITE SWORD"), " D ", " D ", " S ");
        addToolRecipe("god_pickaxe", makeTool(Material.NETHERITE_PICKAXE, "§b§lGOD NETHERITE PICKAXE"), "DDD", " S ", " S ");
        addToolRecipe("god_axe", makeWeapon(Material.NETHERITE_AXE, "§6§lGOD NETHERITE AXE"), "DD ", "DS ", " S ");
        addToolRecipe("god_shovel", makeTool(Material.NETHERITE_SHOVEL, "§e§lGOD NETHERITE SHOVEL"), " D ", " S ", " S ");
        addToolRecipe("god_hoe", makeTool(Material.NETHERITE_HOE, "§a§lGOD NETHERITE HOE"), "DD ", " S ", " S ");

        addArmorRecipe("god_helmet", makeArmor(Material.NETHERITE_HELMET, "§d§lGOD NETHERITE HELMET"), "DDD", "D D", "   ");
        addArmorRecipe("god_chestplate", makeArmor(Material.NETHERITE_CHESTPLATE, "§d§lGOD NETHERITE CHESTPLATE"), "D D", "DDD", "DDD");
        addArmorRecipe("god_leggings", makeArmor(Material.NETHERITE_LEGGINGS, "§d§lGOD NETHERITE LEGGINGS"), "DDD", "D D", "D D");
        addArmorRecipe("god_boots", makeArmor(Material.NETHERITE_BOOTS, "§d§lGOD NETHERITE BOOTS"), "   ", "D D", "D D");

        getLogger().info("GodItems Plugin Enabled!");
    }

    private void addToolRecipe(String key, ItemStack result, String r1, String r2, String r3) {
        ShapedRecipe recipe = new ShapedRecipe(new NamespacedKey(this, key), result);
        recipe.shape(r1, r2, r3);
        recipe.setIngredient('D', Material.DIRT);
        recipe.setIngredient('S', Material.STICK);
        Bukkit.addRecipe(recipe);
    }

    private void addArmorRecipe(String key, ItemStack result, String r1, String r2, String r3) {
        ShapedRecipe recipe = new ShapedRecipe(new NamespacedKey(this, key), result);
        recipe.shape(r1, r2, r3);
        recipe.setIngredient('D', Material.DIRT);
        Bukkit.addRecipe(recipe);
    }

    private ItemStack makeWeapon(Material type, String name) {
        ItemStack item = new ItemStack(type);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.addEnchant(Enchantment.SHARPNESS, 255, true);
        meta.addEnchant(Enchantment.FIRE_ASPECT, 50, true);
        meta.addEnchant(Enchantment.LOOTING, 100, true);
        meta.addEnchant(Enchantment.UNBREAKING, 255, true);
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack makeTool(Material type, String name) {
        ItemStack item = new ItemStack(type);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.addEnchant(Enchantment.EFFICIENCY, 255, true);
        meta.addEnchant(Enchantment.FORTUNE, 100, true);
        meta.addEnchant(Enchantment.UNBREAKING, 255, true);
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack makeArmor(Material type, String name) {
        ItemStack item = new ItemStack(type);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.addEnchant(Enchantment.PROTECTION, 255, true);
        meta.addEnchant(Enchantment.THORNS, 50, true);
        meta.addEnchant(Enchantment.FEATHER_FALLING, 255, true);
        meta.addEnchant(Enchantment.UNBREAKING, 255, true);
        item.setItemMeta(meta);
        return item;
    }
}
