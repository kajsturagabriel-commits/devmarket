package pl.devmarket.commands;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import pl.devmarket.DevMarket;

public class PayCommand implements CommandExecutor {
    
    private final DevMarket plugin;
    private final MiniMessage miniMessage;
    
    public PayCommand(DevMarket plugin) {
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
        
        if (args.length < 2) {
            player.sendMessage(miniMessage.deserialize(prefix + " <red>Użycie: /pay <gracz> <ilość>"));
            return true;
        }
        
        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            String message = plugin.getConfig().getString("messages.player-not-found");
            player.sendMessage(miniMessage.deserialize(prefix + " " + message));
            return true;
        }
        
        if (target.equals(player)) {
            String message = plugin.getConfig().getString("messages.transfer-self");
            player.sendMessage(miniMessage.deserialize(prefix + " " + message));
            return true;
        }
        
        double amount;
        try {
            amount = Double.parseDouble(args[1]);
            if (amount <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            String message = plugin.getConfig().getString("messages.transfer-invalid-amount");
            player.sendMessage(miniMessage.deserialize(prefix + " " + message));
            return true;
        }
        
        plugin.getEconomyManager().createAccount(player);
        plugin.getEconomyManager().createAccount(target);
        
        if (!plugin.getEconomyManager().hasBalance(player.getUniqueId(), amount)) {
            String message = plugin.getConfig().getString("messages.not-enough-money")
                    .replace("%required%", String.format("%.0f", amount));
            player.sendMessage(miniMessage.deserialize(prefix + " " + message));
            return true;
        }
        
        plugin.getEconomyManager().removeBalance(player.getUniqueId(), amount);
        plugin.getEconomyManager().addBalance(target.getUniqueId(), amount);
        
        String successMessage = plugin.getConfig().getString("messages.transfer-success")
                .replace("%amount%", String.format("%.0f", amount))
                .replace("%player%", target.getName());
        player.sendMessage(miniMessage.deserialize(prefix + " " + successMessage));
        
        String receivedMessage = plugin.getConfig().getString("messages.transfer-received")
                .replace("%amount%", String.format("%.0f", amount))
                .replace("%player%", player.getName());
        target.sendMessage(miniMessage.deserialize(prefix + " " + receivedMessage));
        
        return true;
    }
}
