package pl.devmarket.managers;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import pl.devmarket.DevMarket;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class EconomyManager {
    
    private final DevMarket plugin;
    private final Map<UUID, Double> balances;
    private final File dataFile;
    private FileConfiguration dataConfig;
    
    public EconomyManager(DevMarket plugin) {
        this.plugin = plugin;
        this.balances = new HashMap<>();
        this.dataFile = new File(plugin.getDataFolder(), "balances.yml");
        
        loadBalances();
    }
    
    private void loadBalances() {
        if (!dataFile.exists()) {
            try {
                dataFile.getParentFile().mkdirs();
                dataFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        
        dataConfig = YamlConfiguration.loadConfiguration(dataFile);
        
        for (String key : dataConfig.getKeys(false)) {
            UUID uuid = UUID.fromString(key);
            double balance = dataConfig.getDouble(key);
            balances.put(uuid, balance);
        }
    }
    
    public void saveAllBalances() {
        for (Map.Entry<UUID, Double> entry : balances.entrySet()) {
            dataConfig.set(entry.getKey().toString(), entry.getValue());
        }
        
        try {
            dataConfig.save(dataFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public double getBalance(UUID uuid) {
        return balances.getOrDefault(uuid, 0.0);
    }
    
    public void setBalance(UUID uuid, double amount) {
        balances.put(uuid, amount);
        saveBalance(uuid);
    }
    
    public void addBalance(UUID uuid, double amount) {
        double current = getBalance(uuid);
        setBalance(uuid, current + amount);
    }
    
    public boolean removeBalance(UUID uuid, double amount) {
        double current = getBalance(uuid);
        if (current >= amount) {
            setBalance(uuid, current - amount);
            return true;
        }
        return false;
    }
    
    public boolean hasBalance(UUID uuid, double amount) {
        return getBalance(uuid) >= amount;
    }
    
    private void saveBalance(UUID uuid) {
        dataConfig.set(uuid.toString(), balances.get(uuid));
        try {
            dataConfig.save(dataFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void createAccount(Player player) {
        if (!balances.containsKey(player.getUniqueId())) {
            double startingMoney = plugin.getConfig().getDouble("starting-money", 1000);
            setBalance(player.getUniqueId(), startingMoney);
        }
    }
}
