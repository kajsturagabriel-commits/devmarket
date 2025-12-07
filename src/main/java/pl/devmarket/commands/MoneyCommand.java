package pl.devmarket.commands;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import pl.devmarket.DevMarket;

public class MoneyCommand implements CommandExecutor {
    
    private final DevMarket plugin;
    private final MiniMessage miniMessage;
    
    public MoneyCommand(DevMarket plugin) {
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
        String prefix = plugin.getConfig().getString("messages.prefix");
        
        if (args.length == 0) {
            // Pokaż swoje monety
            plugin.getEconomyManager().createAccount(player);
            double balance = plugin.getEconomyManager().getBalance(player.getUniqueId());
            String message = plugin.getConfig().getString("messages.money-balance")
                    .replace("%balance%", String.format("%.0f", balance));
            player.sendMessage(miniMessage.deserialize(prefix + " " + message));
        } else {
            // Pokaż monety innego gracza
            Player target = Bukkit.getPlayer(args[0]);
            if (target == null) {
                String message = plugin.getConfig().getString("messages.player-not-found");
                player.sendMessage(miniMessage.deserialize(prefix + " " + message));
                return true;
            }
            
            plugin.getEconomyManager().createAccount(target);
            double balance = plugin.getEconomyManager().getBalance(target.getUniqueId());
            String message = plugin.getConfig().getString("messages.money-balance-other")
                    .replace("%player%", target.getName())
                    .replace("%balance%", String.format("%.0f", balance));
            player.sendMessage(miniMessage.deserialize(prefix + " " + message));
        }
        
        return true;
    }
}
