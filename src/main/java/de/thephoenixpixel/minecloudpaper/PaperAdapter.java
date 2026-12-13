package de.thephoenixpixel.minecloudpaper;


import de.thephoenixpixel.minecloud.adapter.Adapter;

import java.util.logging.Level;

public class PaperAdapter implements Adapter {

    private final MineCloud_Paper plugin;

    public PaperAdapter(MineCloud_Paper plugin) {
        this.plugin = plugin;
    }


    @Override
    public void shutdown(String msg) {
        plugin.getServer().shutdown();
    }

    @Override
    public void logger_info(String msg) {
        plugin.getLogger().info(msg);
    }

    @Override
    public void logger_warning(String msg) {
        plugin.getLogger().warning(msg);
    }

    @Override
    public void logger_error(String msg) {
        plugin.getLogger().log(Level.SEVERE, "[Error] " + msg);
    }
}
