package net.heapdumb.invsee;

import net.heapdumb.invsee.bootstrap.initializer.ServerInitializer;
import net.heapdumb.invsee.core.util.Log;
import org.bukkit.plugin.java.JavaPlugin;

public final class Invsee extends JavaPlugin {

    private ServerInitializer serverInitializer;

    @Override
    public void onEnable() {
        serverInitializer = new ServerInitializer(this);

        try {
            serverInitializer.initialize();
        } catch (RuntimeException exception) {
            Log.error("[Invsee] The plugin failed to start: " + exception.getMessage());
            getServer().getPluginManager().disablePlugin(this);
        }
    }

    @Override
    public void onDisable() {
        if (serverInitializer != null) serverInitializer.shutdown();

        Log.info("[Invsee] The plugin has been deactivated.");
    }
}
