package net.heapdumb.invsee.invsee.service;

import net.heapdumb.invsee.language.service.LanguageService;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public class InvseeService {

    private final LanguageService languageService;

    public InvseeService(LanguageService languageService) {
        this.languageService = languageService;
    }

    public boolean openInventory(Player player, Player target) {
        Inventory targetInventory = target.getInventory();

        player.openInventory(targetInventory);

        languageService.send(player, "invsee-command.opened-inventory", "player", target.getName());
        return true;
    }

}
