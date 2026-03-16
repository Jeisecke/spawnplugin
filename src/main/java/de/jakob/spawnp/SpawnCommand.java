package de.jakob.spawnp;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.*;
import org.bukkit.entity.Player;

public class SpawnCommand implements CommandExecutor {

  private final SpawnP plugin;
  private final Map<UUID, WaitingEntry> waiting = new ConcurrentHashMap<>();

  public SpawnCommand(SpawnP plugin) {
    this.plugin = plugin;

    // periodic cleanup of stale waiting entries (older than 60s)
    Bukkit.getScheduler()
        .runTaskTimer(
            plugin,
            () -> {
              long now = System.currentTimeMillis();
              waiting.entrySet().removeIf(e -> now - e.getValue().timestamp > 60_000L);
            },
            20L * 30,
            20L * 30);
  }

  @Override
  public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

    if (!(sender instanceof Player player)) {
      sender.sendMessage("Nur Spieler");
      return true;
    }

    if (!player.hasPermission("spawnp.spawn")) {
      player.sendMessage("§cKeine Permission");
      return true;
    }

    Location spawn = plugin.getSpawnLocation();
    if (spawn == null) {
      player.sendMessage("§cSpawn nicht gesetzt");
      return true;
    }

    if (player.hasPermission("spawnp.nocooldown")) {
      player.teleport(spawn);
      player.sendMessage("§aTeleportiert");
      return true;
    }

    UUID uuid = player.getUniqueId();
    Location start = player.getLocation().clone();
    waiting.put(uuid, new WaitingEntry(start, System.currentTimeMillis()));

    player.sendMessage("§eTeleport in 10 Sekunden – nicht bewegen");

    Bukkit.getScheduler()
        .runTaskLater(
            plugin,
            () -> {
              Player p = Bukkit.getPlayer(uuid);
              if (p == null || !p.isOnline()) {
                waiting.remove(uuid);
                return;
              }

              Location now = p.getLocation();
              WaitingEntry oldEntry = waiting.get(uuid);

              if (oldEntry == null) return;

              Location old = oldEntry.loc;
              if (now.distanceSquared(old) > 0.1) {
                p.sendMessage("§cTeleport abgebrochen (Bewegung)");
                waiting.remove(uuid);
                return;
              }

              p.teleport(spawn);
              p.sendMessage("§aTeleportiert");
              waiting.remove(uuid);
            },
            20L * 10);

    return true;
  }

  private static class WaitingEntry {
    final Location loc;
    final long timestamp;

    WaitingEntry(Location loc, long timestamp) {
      this.loc = loc;
      this.timestamp = timestamp;
    }
  }
}
