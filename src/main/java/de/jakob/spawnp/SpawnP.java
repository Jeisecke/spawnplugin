package de.jakob.spawnp;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;

public class SpawnP extends JavaPlugin {

  private static SpawnP instance;
  private Location spawnLocation;

  @Override
  public void onEnable() {
    instance = this;

    saveDefaultConfig();
    loadSpawn();

    getCommand("spawn").setExecutor(new SpawnCommand(this));
    getCommand("setspawn").setExecutor(new SetSpawnCommand(this));

    Bukkit.getLogger().info("SpawnP geladen");
  }

  public Location getSpawnLocation() {
    return spawnLocation;
  }

  public void setSpawnLocation(Location loc) {
    spawnLocation = loc;

    getConfig().set("spawn.world", loc.getWorld().getName());
    getConfig().set("spawn.x", loc.getX());
    getConfig().set("spawn.y", loc.getY());
    getConfig().set("spawn.z", loc.getZ());
    getConfig().set("spawn.yaw", loc.getYaw());
    getConfig().set("spawn.pitch", loc.getPitch());
    saveConfig();
  }

  private void loadSpawn() {
    if (!getConfig().contains("spawn.world")) return;

    spawnLocation =
        new Location(
            Bukkit.getWorld(getConfig().getString("spawn.world")),
            getConfig().getDouble("spawn.x"),
            getConfig().getDouble("spawn.y"),
            getConfig().getDouble("spawn.z"),
            (float) getConfig().getDouble("spawn.yaw"),
            (float) getConfig().getDouble("spawn.pitch"));
  }
}
