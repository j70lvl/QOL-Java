// idea: extended-ui

package qol.features;

import mindustry.Vars;
import qol.utils.Data;
import qol.utils.Schedule;

public class AutoFill {

    public static void init() {
        if (Data.enabled("autofill")) Schedule.start(Data.getInt("autofill-ms") / 1000f, AutoFill::lelee);

        Data.onChangeBool("autofill", enabled -> {
            if (enabled) {
                if (!Schedule.isScheduled("autofill"))
                    Schedule.start(Data.getInt("autofill-ms") / 1000f, AutoFill::lelee);
            } else if (Schedule.isScheduled("autofill"))
                    Schedule.stop("autofill");
        });

        Data.onChangeInt("autofill-ms", ms -> {
            if (Data.getBool("autofill") && Schedule.isScheduled("autofill")) {
                Schedule.stop("autofill");
                Schedule.start(ms / 1000f, AutoFill::lelee);
            }
        });
    }

    private static void lelee() {
        Vars.netServer.adminRequest(Vars.player, null, null, null);
    }
}
