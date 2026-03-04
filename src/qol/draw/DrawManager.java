package qol.draw;

import static arc.Core.camera;

import arc.Events;
import arc.math.geom.Vec2;
import mindustry.game.EventType.Trigger;
import qol.draw.groups.Buildings;
import qol.draw.groups.Units;

public class DrawManager {
    private static float minX, maxX, minY, maxY;

    public static void init() {
        Events.run(Trigger.draw, DrawManager::draw);
    }

    public static boolean isVisible(float x, float y) {
        return y > minY && y < maxY && x > minX && x < maxX;
    }

    private static void draw() {
       updateVars();
       Buildings.startDrawing();
       Units.startDrawing();
    }
    
    private static void updateVars() {
        Vec2 pos = camera.position;
        float x = pos.x;
        float y = pos.y;
        float halfWidth = camera.width / 2;
        float halfHeight= camera.height / 2;
        minX = x - halfWidth;
        maxX = x + halfWidth;
        minY = y - halfHeight;
        maxY = y + halfHeight;
    }
}
