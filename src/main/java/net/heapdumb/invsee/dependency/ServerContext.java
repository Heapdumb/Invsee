package net.heapdumb.invsee.dependency;

import net.heapdumb.invsee.invsee.service.EnderchestService;
import net.heapdumb.invsee.invsee.service.InvseeService;
import net.heapdumb.invsee.language.service.LanguageService;
import org.bukkit.plugin.java.JavaPlugin;

public class ServerContext {
    private final LanguageService languageService;
    private final InvseeService invseeService;
    private final EnderchestService enderchestService;

    public ServerContext(JavaPlugin javaPlugin) {
        this.languageService = new LanguageService(javaPlugin);
        this.invseeService = new InvseeService(languageService);
        this.enderchestService = new EnderchestService(languageService);
    }

    public LanguageService getLanguageService() {
        return languageService;
    }

    public InvseeService getInvseeService() {
        return invseeService;
    }

    public EnderchestService getEnderchestService() {
        return enderchestService;
    }
}
