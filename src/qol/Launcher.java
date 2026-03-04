package qol;

import arc.Core;
import arc.Events;
import arc.func.Cons;
import arc.input.KeyBind;
import arc.input.KeyCode;
import mindustry.Vars;
import mindustry.game.EventType.ClientLoadEvent;
import mindustry.game.EventType.Trigger;
import mindustry.mod.Mod;
import qol.draw.DrawManager;
import qol.features.AutoFill;
import qol.features.CustomTextures;
import qol.features.MineableToggler;
import qol.ui.SettingsBuilder;
import qol.utils.Data;

public class Launcher extends Mod {

    private static void main() {
        CustomTextures.init();
    }

    private static void clientLoaded() {
        Data.init();
        SettingsBuilder.init();
        DrawManager.init();
        MineableToggler.init();
        AutoFill.init();
    }

    @Override
    public void init() {
        main();
        Cons<ClientLoadEvent> cons = new Cons<>() {
            @Override
            public void get(ClientLoadEvent event) {
                checkUpdate();
                clientLoaded();
                Events.remove(ClientLoadEvent.class, this);
            }
        };
        Events.on(ClientLoadEvent.class, cons);
    }

    private static void checkUpdate() {
        Vars.mods.get
    }
}