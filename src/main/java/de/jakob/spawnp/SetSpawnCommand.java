package de.jakob.spawnp;

import org.bukkit.command.*;
import org.bukkit.entity.Player;

public class SetSpawnCommand implements CommandExecutor {

  private final SpawnP plugin;

  public SetSpawnCommand(SpawnP plugin) {
    this.plugin = plugin;
  }

  @Override
  public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

    if (!(sender instanceof Player player)) {
      sender.sendMessage("Nur Spieler");
      return true;
    }

    if (!player.hasPermission("spawnp.spawnset")) {
      player.sendMessage("§cKeine Permission");
      return true;
    }

    plugin.setSpawnLocation(player.getLocation());
    player.sendMessage("§aSpawn gesetzt");
    return true;
  }
}
