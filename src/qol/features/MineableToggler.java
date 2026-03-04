// idea: extended-ui

package qol.features;

import arc.struct.Seq;
import mindustry.Vars;
import mindustry.world.Block;
import qol.utils.Data;

public class MineableToggler {
    private static Seq<Block> modifiedBlocks = new Seq<>();
    
    public static void init() {
        if (Data.enabled("PlayerMineable")) makeAllMineble();

        Data.onChangeBool("PlayerMineable", enabled -> {
            if (enabled) {
                if (modifiedBlocks.isEmpty()) makeAllMineble();
            } else {
                for (Block block : modifiedBlocks) {
                    block.playerUnmineable = true;
                }
                modifiedBlocks.clear();
            }
        });
    }

    public static void makeAllMineble() {
        Vars.content.blocks().each(block -> {
            if (block.playerUnmineable) {
                block.playerUnmineable = false;
                modifiedBlocks.add(block);
            }
        });
    }

    public static void removeMineble() {
        modifiedBlocks.each(block ->
            block.playerUnmineable = true
        );
        modifiedBlocks.clear();
    }
}