package qol.draw.groups;

import static qol.draw.DrawManager.isVisible;
import static qol.utils.Data.enabled;

import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Lines;
import mindustry.Vars;
import mindustry.ai.types.LogicAI;
import mindustry.entities.units.UnitController;
import mindustry.gen.Building;
import mindustry.gen.Groups;
import mindustry.gen.Player;
import mindustry.gen.Unit;

public class Units {
    private static float unitX, unitY, hitSize;
    private static Player player;
    
    public static void startDrawing() {
        Groups.unit.each(unit -> {
            if (isVisible(unit.x, unit.y)) {
                drawUnit(unit);
            }
        });
    }

    private static void drawUnit(Unit unit) {
        UnitController ai = unit.controller();
        hitSize = unit.hitSize;
        unitX = unit.x;
        unitY = unit.y;

        Lines.stroke(0.33f, unit.team.color);
        Draw.color(unit.team.color);

        if (ai instanceof LogicAI) {
            Building processor = ((LogicAI)ai).controller;
            logicLine(processor);
            logicTimer(ai);
        } else if (ai instanceof Player currentPlayer) {
            if (currentPlayer == Vars.player) {
                miningRange();
                buildingRange();
            } else {
                player = currentPlayer;
                cursor();
                plans();
            }
        }
        hitbox();
    }

    private static void logicLine(Building processor) {
        if (enabled("logicLine")) {
            Lines.line(unitX, unitY, processor.x, processor.y);
        }
    }

    private static void logicTimer(UnitController controller) {
        if (enabled("logicTimer")) {

        }
    }

    private static void cursor() {
        if (enabled("cursor")) {
            Lines.line(unitX, unitY, player.x, player.y);
        }
    }

    private static void plans() {
        if (enabled("plans")) {

        }
    }

    private static void miningRange() {
        if (enabled("miningRange")) {

        }
    }

    private static void buildingRange() {
        if (enabled("buildingRange")) {
            Lines.circle(player.x, player.y, Vars.buildingRange);
        }
    }

    private static void hitbox() {
        if (enabled("hitbox")) {
            Lines.square(unitX, unitY, hitSize);
        }
    }
}
