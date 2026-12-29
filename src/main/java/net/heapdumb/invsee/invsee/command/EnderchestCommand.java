package net.heapdumb.invsee.invsee.command;

import net.heapdumb.invsee.core.command.BaseCommand;
import net.heapdumb.invsee.invsee.service.EnderchestService;
import net.heapdumb.invsee.language.service.LanguageService;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class EnderchestCommand extends BaseCommand {

    private final LanguageService languageService;
    private final EnderchestService enderchestService;

    public EnderchestCommand(LanguageService languageService, EnderchestService enderchestService) {
        super(languageService);
        this.languageService = languageService;
        this.enderchestService = enderchestService;
    }

    @Override
    public boolean onCommand(Player player, String[] args) {

        if (args.length == 0) {
            languageService.send(player, "command.ecsee.usage");
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            languageService.send(player, "command.player-offline", "player", args[0]);
            return true;
        }

        return enderchestService.openEnderchest(player, target);
    }

    @Override
    public String getPermission() {
        return "invsee.command.ecsee";
    }
}
