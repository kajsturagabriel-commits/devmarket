package pl.devmarket.listeners;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import pl.devmarket.DevMarket;
import pl.devmarket.managers.ShopManager;

public class ShopListener implements Listener {
    
    private final DevMarket plugin;
    private final MiniMessage miniMessage;
    
    public ShopListener(DevMarket plugin) {
        this.plugin = plugin;
        this.miniMessage = MiniMessage.miniMessage();
    }
    
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;
        
        Player player = (Player) event.getWhoClicked();
        ItemStack clicked = event.getCurrentItem();
        
        if (clicked == null || !clicked.hasItemMeta()) return;
        
        String title = event.getView().title().toString();
        
        // Główne menu sklepu
        if (title.contains("ᴅᴇᴠᴍᴀʀᴋᴇᴛ")) {
            event.setCancelled(true);
            
            String categoryKey = plugin.getShopManager().getCategoryBySlot(event.getSlot());
            if (categoryKey != null) {
                player.openInventory(plugin.getShopManager().createCategoryGUI(categoryKey));
            }
            return;
        }
        
        // Menu kategorii
        if (title.contains("ʙʟᴏᴋɪ") || title.contains("ɴᴀʀᴢᴇᴅᴢɪᴀ") || title.contains("ᴊᴇᴅᴢᴇɴɪᴇ")) {
            event.setCancelled(true);
            
            // Przycisk powrotu
            if (event.getSlot() == 49) {
                player.openInventory(plugin.getShopManager().createMainShopGUI());
                return;
            }
            
            // Sprawdź czy kliknięto na tło
            if (clicked.getType().toString().contains("GLASS_PANE")) {
                return;
            }
            
            // Znajdź kategorię
            String categoryKey = null;
            if (title.contains("ʙʟᴏᴋɪ")) categoryKey = "blooki";
            else if (title.contains("ɴᴀʀᴢᴇᴅᴢɪᴀ")) categoryKey = "narzedzia";
            else if (title.contains("ᴊᴇᴅᴢᴇɴɪᴇ")) categoryKey = "jedzenie";
            
            if (categoryKey != null) {
                ShopManager.ShopItemData itemData = plugin.getShopManager().getItemData(categoryKey, event.getSlot());
                
                if (itemData != null) {
                    String prefix = plugin.getConfig().getString("messages.prefix");
                    
                    // Sprawdź czy gracz ma miejsce w ekwipunku
                    if (player.getInventory().firstEmpty() == -1) {
                        String message = plugin.getConfig().getString("messages.inventory-full");
                        player.sendMessage(miniMessage.deserialize(prefix + " " + message));
                        player.closeInventory();
                        return;
                    }
                    
                    // Sprawdź czy gracz ma wystarczająco monet
                    if (!plugin.getEconomyManager().hasBalance(player.getUniqueId(), itemData.price)) {
                        String message = plugin.getConfig().getString("messages.not-enough-money")
                                .replace("%required%", String.valueOf(itemData.price));
                        player.sendMessage(miniMessage.deserialize(prefix + " " + message));
                        return;
                    }
                    
                    // Wykonaj zakup
                    plugin.getEconomyManager().removeBalance(player.getUniqueId(), itemData.price);
                    ItemStack purchasedItem = new ItemStack(itemData.material, itemData.amount);
                    player.getInventory().addItem(purchasedItem);
                    
                    String message = plugin.getConfig().getString("messages.purchase-success")
                            .replace("%item%", miniMessage.stripTags(itemData.displayName))
                            .replace("%price%", String.valueOf(itemData.price));
                    player.sendMessage(miniMessage.deserialize(prefix + " " + message));
                }
            }
        }
    }
}
