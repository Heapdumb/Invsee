package net.heapdumb.invsee.invsee.service;

import net.heapdumb.invsee.language.service.LanguageService;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public class EnderchestService {

    private final LanguageService languageService;

    public EnderchestService(LanguageService languageService) {
        this.languageService = languageService;
    }

    public boolean openEnderchest(Player player, Player target) {
        Inventory enderchest = target.getEnderChest();

        player.openInventory(enderchest);
        languageService.send(player, "ecsee-command.opened-enderchest", "player", target.getName());

        return true;
    }

}
