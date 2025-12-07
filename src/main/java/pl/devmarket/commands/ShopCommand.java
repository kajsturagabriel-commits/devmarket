package pl.devmarket.commands;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import pl.devmarket.DevMarket;

public class ShopCommand implements CommandExecutor {
    
    private final DevMarket plugin;
    private final MiniMessage miniMessage;
    
    public ShopCommand(DevMarket plugin) {
        this.plugin = plugin;
        this.miniMessage = MiniMessage.miniMessage();
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Ta komenda jest tylko dla graczy!");
            return true;
        }
        
        Player player = (Player) sender;
        
        // Utwórz konto jeśli nie istnieje
        plugin.getEconomyManager().createAccount(player);
        
        // Otwórz GUI
        player.openInventory(plugin.getShopManager().createMainShopGUI());
        
        String prefix = plugin.getConfig().getString("messages.prefix");
        String message = plugin.getConfig().getString("messages.shop-opened");
        player.sendMessage(miniMessage.deserialize(prefix + " " + message));
        
        return true;
    }
}
