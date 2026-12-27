package net.heapdumb.invsee.language.service;

import org.bukkit.entity.Player;

public class LanguageService {
    public boolean send(Player player, String[] args) {
        String name = player.getName();

        System.out.println(name);

        return true;
    }
}
