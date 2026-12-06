package sa302.domain.generation;

import sa302.domain.model.*;

/** Builds a level for a new game (Start new game, contract CO1). Phase I demo: fixed layout. */
public class LevelGenerator {

    public Level generateLevel() {
        Level lv = new Level("Demo", new String[] {
            "############",
            "#..........#",
            "#..####....#",
            "#.....#....#",
            "#.....#..#.#",
            "#........#.#",
            "#..........#",
            "############"
        });
        lv.addEnemy(new Enemy("ALIEN", 25, 4, 1, 50), lv.getTile(5, 7));
        return lv;
    }

    public Item createTargetItem() {
        Item target = new Item(99, "Golden Chip", ItemKind.KEY, 0, 0, 0);
        target.setTarget(true);
        return target;
    }
}
