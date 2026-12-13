package de.thephoenixpixel.minecloudpaper.events;

import de.thephoenixpixel.minecloud.types.CloudPlayer;
import de.thephoenixpixel.minecloudpaper.MineCloud_Paper;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoin implements Listener {

    private final MineCloud_Paper plugin;

    public PlayerJoin(MineCloud_Paper plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        this.plugin.getCloud().getEvents().onPlayerJoinServerEvent(new CloudPlayer(player.getUniqueId(), player.getName()));
    }

}
