package net.heapdumb.invsee.invsee.command;

import net.heapdumb.invsee.core.command.BaseCommand;
import net.heapdumb.invsee.invsee.service.InvseeService;
import net.heapdumb.invsee.language.service.LanguageService;
import org.bukkit.entity.Player;

public class InvseeCommand extends BaseCommand {

    private final InvseeService invseeService;

    protected InvseeCommand(LanguageService languageService, InvseeService invseeService) {
        super(languageService);
        this.invseeService = invseeService;
    }

    @Override
    public boolean onCommand(Player player, String[] args) {
        return true;
    }

    @Override
    public String getPermission() {
        return "invsee.command";
    }
}
