package pl.devmarket.managers;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import pl.devmarket.DevMarket;

import java.util.ArrayList;
import java.util.List;

public class ShopManager {
    
    private final DevMarket plugin;
    private final MiniMessage miniMessage;
    
    public ShopManager(DevMarket plugin) {
        this.plugin = plugin;
        this.miniMessage = MiniMessage.miniMessage();
    }
    
    public Inventory createMainShopGUI() {
        Component title = miniMessage.deserialize("<gradient:#FF6B6B:#4ECDC4>✦ ᴅᴇᴠᴍᴀʀᴋᴇᴛ ✦</gradient>");
        Inventory inv = Bukkit.createInventory(null, 27, title);
        
        // Wypełnij tło
        ItemStack glass = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
        ItemMeta glassMeta = glass.getItemMeta();
        glassMeta.displayName(Component.text(""));
        glass.setItemMeta(glassMeta);
        
        for (int i = 0; i < 27; i++) {
            if (i != 11 && i != 13 && i != 15) {
                inv.setItem(i, glass);
            }
        }
        
        // Dodaj kategorie
        ConfigurationSection categories = plugin.getConfig().getConfigurationSection("shop.categories");
        if (categories != null) {
            for (String categoryKey : categories.getKeys(false)) {
                ConfigurationSection category = categories.getConfigurationSection(categoryKey);
                if (category != null) {
                    String displayName = category.getString("display-name");
                    String iconName = category.getString("icon");
                    int slot = category.getInt("slot");
                    
                    Material icon = Material.valueOf(iconName);
                    ItemStack item = new ItemStack(icon);
                    ItemMeta meta = item.getItemMeta();
                    
                    meta.displayName(miniMessage.deserialize(displayName));
                    
                    List<Component> lore = new ArrayList<>();
                    lore.add(Component.text(""));
                    lore.add(miniMessage.deserialize("<gray>┌─────────────────┐"));
                    lore.add(miniMessage.deserialize("<gradient:#FFD700:#FFA500>  ᴋʟɪᴋɴɪᴊ ᴀʙʏ ᴏᴛᴡᴏʀᴢʏᴄ</gradient>"));
                    lore.add(miniMessage.deserialize("<gray>└─────────────────┘"));
                    
                    meta.lore(lore);
                    item.setItemMeta(meta);
                    
                    inv.setItem(slot, item);
                }
            }
        }
        
        return inv;
    }
    
    public Inventory createCategoryGUI(String categoryKey) {
        ConfigurationSection category = plugin.getConfig().getConfigurationSection("shop.categories." + categoryKey);
        if (category == null) return null;
        
        String displayName = category.getString("display-name");
        Component title = miniMessage.deserialize(displayName);
        Inventory inv = Bukkit.createInventory(null, 54, title);
        
        // Wypełnij tło
        ItemStack glass = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta glassMeta = glass.getItemMeta();
        glassMeta.displayName(Component.text(""));
        glass.setItemMeta(glassMeta);
        
        for (int i = 0; i < 54; i++) {
            inv.setItem(i, glass);
        }
        
        // Dodaj przycisk powrotu
        ItemStack back = new ItemStack(Material.ARROW);
        ItemMeta backMeta = back.getItemMeta();
        backMeta.displayName(miniMessage.deserialize("<gradient:#FF6B6B:#4ECDC4>« ᴘᴏᴡʀᴏᴛ</gradient>"));
        back.setItemMeta(backMeta);
        inv.setItem(49, back);
        
        // Dodaj przedmioty
        ConfigurationSection items = category.getConfigurationSection("items");
        if (items != null) {
            int slot = 10;
            for (String itemKey : items.getKeys(false)) {
                ConfigurationSection itemSection = items.getConfigurationSection(itemKey);
                if (itemSection != null) {
                    ItemStack item = createShopItem(itemSection, categoryKey, itemKey);
                    inv.setItem(slot, item);
                    slot++;
                    if (slot % 9 == 8) slot += 2;
                    if (slot >= 44) break;
                }
            }
        }
        
        return inv;
    }
    
    private ItemStack createShopItem(ConfigurationSection itemSection, String categoryKey, String itemKey) {
        String materialName = itemSection.getString("material");
        Material material = Material.valueOf(materialName);
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        
        String displayName = itemSection.getString("display-name");
        meta.displayName(miniMessage.deserialize(displayName));
        
        List<Component> lore = new ArrayList<>();
        List<String> configLore = itemSection.getStringList("lore");
        for (String line : configLore) {
            lore.add(miniMessage.deserialize(line));
        }
        meta.lore(lore);
        
        // Dodaj NBT do identyfikacji
        meta.setCustomModelData(categoryKey.hashCode() + itemKey.hashCode());
        
        item.setItemMeta(meta);
        return item;
    }
    
    public String getCategoryBySlot(int slot) {
        ConfigurationSection categories = plugin.getConfig().getConfigurationSection("shop.categories");
        if (categories != null) {
            for (String categoryKey : categories.getKeys(false)) {
                ConfigurationSection category = categories.getConfigurationSection(categoryKey);
                if (category != null && category.getInt("slot") == slot) {
                    return categoryKey;
                }
            }
        }
        return null;
    }
    
    public ShopItemData getItemData(String categoryKey, int slot) {
        ConfigurationSection category = plugin.getConfig().getConfigurationSection("shop.categories." + categoryKey);
        if (category == null) return null;
        
        ConfigurationSection items = category.getConfigurationSection("items");
        if (items == null) return null;
        
        int currentSlot = 10;
        for (String itemKey : items.getKeys(false)) {
            if (currentSlot == slot) {
                ConfigurationSection itemSection = items.getConfigurationSection(itemKey);
                if (itemSection != null) {
                    Material material = Material.valueOf(itemSection.getString("material"));
                    int price = itemSection.getInt("price");
                    int amount = itemSection.getInt("amount");
                    String displayName = itemSection.getString("display-name");
                    
                    return new ShopItemData(material, price, amount, displayName);
                }
            }
            currentSlot++;
            if (currentSlot % 9 == 8) currentSlot += 2;
            if (currentSlot >= 44) break;
        }
        
        return null;
    }
    
    public static class ShopItemData {
        public final Material material;
        public final int price;
        public final int amount;
        public final String displayName;
        
        public ShopItemData(Material material, int price, int amount, String displayName) {
            this.material = material;
            this.price = price;
            this.amount = amount;
            this.displayName = displayName;
        }
    }
}
