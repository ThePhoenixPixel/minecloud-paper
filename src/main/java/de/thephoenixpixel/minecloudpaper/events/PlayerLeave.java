package de.thephoenixpixel.minecloudpaper.events;

import de.thephoenixpixel.minecloud.types.CloudPlayer;
import de.thephoenixpixel.minecloudpaper.MineCloud_Paper;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerLeave implements Listener {

    private final MineCloud_Paper plugin;

    public PlayerLeave(MineCloud_Paper plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        plugin.getCloud().getEvents().onPlayerLeaveServerEvent(new CloudPlayer(player.getUniqueId(), player.getName()));
    }

}
