package qol.draw.groups;

import mindustry.gen.Groups;
import mindustry.world.blocks.production.Drill.DrillBuild;

import static qol.draw.DrawManager.isVisible;

import mindustry.gen.Building;

public class Buildings {

    public static void startDrawing() {
        Groups.build.each(build -> {
            if (isVisible(build.x, build.y)) {
                drawBuild(build);
            }
        });
    }

    private static void drawBuild(Building build) {
        if (build instanceof DrillBuild drill) itemDrill(drill);
    }

    private static void itemDrill(DrillBuild drill) {
        
    }
}
