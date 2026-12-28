package net.heapdumb.invsee.invsee.command;

import net.heapdumb.invsee.core.command.BaseCommand;
import net.heapdumb.invsee.invsee.service.InvseeService;
import net.heapdumb.invsee.language.service.LanguageService;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class InvseeCommand extends BaseCommand {

    private final InvseeService invseeService;

    public InvseeCommand(LanguageService languageService, InvseeService invseeService) {
        super(languageService);
        this.invseeService = invseeService;
    }

    @Override
    public boolean onCommand(Player player, String[] args) {

        if (args.length == 0) {
            languageService.send(player, "invsee-command.usage");
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            languageService.send(player, "command.player-offline", "player", args[0]);
            return true;
        }

        return invseeService.openInventory(player, target);
    }

    @Override
    public String getPermission() {
        return "invsee.command.invsee";
    }
}
