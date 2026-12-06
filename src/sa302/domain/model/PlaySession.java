package sa302.domain.model;

/** Receives the system operations from GameController and coordinates the domain objects. */
public class PlaySession {
    private int elapsedTime;
    private boolean isPaused;
    private final Hero hero;
    private final Level level;

    public PlaySession(Level level, Hero hero) {
        this.level = level;
        this.hero = hero;
    }

    /** System operation move(direction), contract CO3. */
    public void move(Direction direction) {
        if (isPaused) return;
        Tile old = hero.getTile();
        Tile next = level.getNeighbor(old, direction);
        boolean free = next != null && next.isFree();
        if (free) {
            hero.moveTo(next);
        }
    }

    /** System operation equip(itemID), contract CO10. */
    public void equip(int itemID) {
        hero.equip(itemID);
    }

    public void pause() { isPaused = true; }

    public Hero getHero() { return hero; }
    public Level getLevel() { return level; }
    public boolean isPaused() { return isPaused; }
    public int getElapsedTime() { return elapsedTime; }
}
