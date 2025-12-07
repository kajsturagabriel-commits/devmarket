package pl.devmarket.commands;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import pl.devmarket.DevMarket;

public class DevMarketCommand implements CommandExecutor {
    
    private final DevMarket plugin;
    private final MiniMessage miniMessage;
    
    public DevMarketCommand(DevMarket plugin) {
        this.plugin = plugin;
        this.miniMessage = MiniMessage.miniMessage();
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("devmarket.admin")) {
            sender.sendMessage(miniMessage.deserialize("<red>✘ Nie masz uprawnień!"));
            return true;
        }
        
        if (args.length == 0) {
            sender.sendMessage(miniMessage.deserialize("<gradient:#FF6B6B:#4ECDC4>═══════════════════════════</gradient>"));
            sender.sendMessage(miniMessage.deserialize("<gradient:#FF6B6B:#4ECDC4>   ᴅᴇᴠᴍᴀʀᴋᴇᴛ v1.0.0</gradient>"));
            sender.sendMessage(miniMessage.deserialize("<gray>   System sklepu z gradientami"));
            sender.sendMessage(miniMessage.deserialize("<gradient:#FF6B6B:#4ECDC4>═══════════════════════════</gradient>"));
            sender.sendMessage(miniMessage.deserialize("<yellow>/devmarket reload <gray>- Przeładuj plugin"));
            sender.sendMessage(miniMessage.deserialize("<gradient:#FF6B6B:#4ECDC4>═══════════════════════════</gradient>"));
            return true;
        }
        
        if (args[0].equalsIgnoreCase("reload")) {
            plugin.reloadConfig();
            plugin.getEconomyManager().saveAllBalances();
            
            String prefix = plugin.getConfig().getString("messages.prefix");
            String message = plugin.getConfig().getString("messages.reload-success");
            sender.sendMessage(miniMessage.deserialize(prefix + " " + message));
            return true;
        }
        
        return true;
    }
}
