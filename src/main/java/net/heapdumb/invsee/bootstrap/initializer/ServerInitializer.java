package net.heapdumb.invsee.bootstrap.initializer;

import net.heapdumb.invsee.bootstrap.registry.CommandRegistry;
import net.heapdumb.invsee.core.util.Log;
import net.heapdumb.invsee.dependency.ServerContext;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class ServerInitializer {

    private final JavaPlugin javaPlugin;
    private ServerContext serverContext;

    public ServerInitializer(JavaPlugin javaPlugin) {
        this.javaPlugin = javaPlugin;
    }

    public void initialize() {
        javaPlugin.saveDefaultConfig();

        serverContext = new ServerContext(javaPlugin);
        new CommandRegistry(javaPlugin, serverContext).register();

        Log.info("[Invsee] The plugin has been started successfully!");
    }

    public void shutdown() {
        if (serverContext == null) return;

        Bukkit.getOnlinePlayers().forEach(player -> {

        });
    }
}
