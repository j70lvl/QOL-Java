package qol.ui;

import static qol.utils.Data.withPref;

import mindustry.Vars;
import mindustry.gen.Icon;
import mindustry.ui.dialogs.SettingsMenuDialog;
import mindustry.ui.dialogs.SettingsMenuDialog.SettingsTable;
import qol.utils.Data;

@SuppressWarnings("unused")

public class SettingsBuilder {
    
    private static SettingsTable table;

    public static void init() {
        SettingsMenuDialog menu = Vars.ui.settings;
        menu.hidden(SettingsBuilder::applySettings);
        menu.addCategory(Data.bundle("category"), Icon.settingsSmall, t -> { table = t; build(); });
    }

    private static void build() {
        
    }

    private static void check(String key, boolean def) {
        table.checkPref(withPref(key), def);
    }
    
    private static void slider(String key, int def, int min, int max) {
        table.sliderPref(withPref(key), def, min, max, String::valueOf);
    }
    
    private static void slider(String key, int def, int min, int max, String suffix) {
        table.sliderPref(withPref(key), def, min, max, i -> i + suffix);
    }

    private static void applySettings() {

    }
}
