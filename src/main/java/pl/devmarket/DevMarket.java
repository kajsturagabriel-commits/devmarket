package pl.devmarket;

import org.bukkit.plugin.java.JavaPlugin;
import pl.devmarket.commands.*;
import pl.devmarket.listeners.ShopListener;
import pl.devmarket.managers.EconomyManager;
import pl.devmarket.managers.ShopManager;

public final class DevMarket extends JavaPlugin {
    
    private static DevMarket instance;
    private EconomyManager economyManager;
    private ShopManager shopManager;
    
    @Override
    public void onEnable() {
        instance = this;
        
        // Zapisz domyślną konfigurację
        saveDefaultConfig();
        
        // Inicjalizuj managery
        economyManager = new EconomyManager(this);
        shopManager = new ShopManager(this);
        
        // Rejestruj komendy
        getCommand("sklep").setExecutor(new ShopCommand(this));
        getCommand("devmarket").setExecutor(new DevMarketCommand(this));
        getCommand("monety").setExecutor(new MoneyCommand(this));
        getCommand("pay").setExecutor(new PayCommand(this));
        
        // Rejestruj listenery
        getServer().getPluginManager().registerEvents(new ShopListener(this), this);
        
        getLogger().info("DevMarket został włączony!");
        getLogger().info("Plugin stworzony z miłością <3");
    }
    
    @Override
    public void onDisable() {
        economyManager.saveAllBalances();
        getLogger().info("DevMarket został wyłączony!");
    }
    
    public static DevMarket getInstance() {
        return instance;
    }
    
    public EconomyManager getEconomyManager() {
        return economyManager;
    }
    
    public ShopManager getShopManager() {
        return shopManager;
    }
}
