package net.heapdumb.invsee.core.text;

public class Messages {

    private Messages() {

    }

    private static final String TITLE = "§x§F§F§6§A§4§5§lI§x§F§F§7§D§4§3§ln§x" +
            "§F§F§9§0§4§2§lv§x§F§F§A§2§4§0§ls§x§F§F§B§5§3§F§le§x§F§F§C§8§3§D§le";
    private static final String PREFIX = TITLE + " §8| §r";

    public static String getTITLE() {
        return TITLE;
    }

    public static String getPREFIX() {
        return PREFIX;
    }
}
