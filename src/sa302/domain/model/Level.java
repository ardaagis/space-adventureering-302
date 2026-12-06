package sa302.domain.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Level {
    private String name;
    private final Tile[][] tiles;
    private final List<Enemy> enemies = new ArrayList<>();
    private final Random random = new Random();

    /** Each string is one row: '#' = wall, '.' = floor. */
    public Level(String name, String[] layout) {
        this.name = name;
        tiles = new Tile[layout.length][layout[0].length()];
        for (int r = 0; r < layout.length; r++)
            for (int c = 0; c < layout[r].length(); c++)
                tiles[r][c] = new Tile(r, c, layout[r].charAt(c) == '#');
    }

    /** Sequence diagram "move": the neighbouring tile, or null outside the map. */
    public Tile getNeighbor(Tile t, Direction d) {
        int r = t.getRow() + d.dRow, c = t.getColumn() + d.dCol;
        if (r < 0 || c < 0 || r >= tiles.length || c >= tiles[0].length) return null;
        return tiles[r][c];
    }

    /** Sequence diagram "selectMapSource". */
    public void placeOnFreeTile(Hero h) { h.placeOn(randomFreeTile()); }

    public Tile randomFreeTile() {
        while (true) {
            Tile t = tiles[random.nextInt(tiles.length)][random.nextInt(tiles[0].length)];
            if (t.isFree()) return t;
        }
    }

    public void addEnemy(Enemy e, Tile t) { enemies.add(e); t.setOccupant(e); }

    public Tile getTile(int row, int column) { return tiles[row][column]; }
    public int getRows() { return tiles.length; }
    public int getColumns() { return tiles[0].length; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
