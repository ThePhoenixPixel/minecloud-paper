package de.thephoenixpixel.minecloudpaper;

import de.thephoenixpixel.minecloud.Cloud;
import de.thephoenixpixel.minecloudpaper.events.PlayerJoin;
import de.thephoenixpixel.minecloudpaper.events.PlayerLeave;
import org.bukkit.plugin.java.JavaPlugin;

public final class MineCloud_Paper extends JavaPlugin {

    private Cloud cloud;


    @Override
    public void onEnable() {
        // Plugin startup logic
        this.cloud = new Cloud(new PaperAdapter(this));
        register();

        if (!cloud.start()) {
            getServer().shutdown();
        };
    }

    @Override
    public void onDisable() {
        this.cloud.shutdown("Server Disable");
    }

    private void register() {
        this.getServer().getPluginManager().registerEvents(new PlayerJoin(this), this);
        this.getServer().getPluginManager().registerEvents(new PlayerLeave(this), this);
    }

    public Cloud getCloud() {
        return this.cloud;
    }

}
