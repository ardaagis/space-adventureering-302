package sa302.domain.model;

public class Hero extends Character {
    public static final int MOVE_COST = 1;

    private Tile tile;
    private final Inventory inventory;
    private Item weapon;
    private Item armor;

    public Hero(int hp, int str, int shield, int energy) {
        super(hp, str, shield, energy);
        this.inventory = new Inventory();
    }

    public Tile getTile() { return tile; }

    /** Used by Level.placeOnFreeTile when a game starts. */
    void placeOn(Tile start) { tile = start; start.setOccupant(this); }

    /** Sequence diagram "move", inside the opt [free == true] frame. */
    public void moveTo(Tile next) {
        tile.removeOccupant();
        next.setOccupant(this);
        tile = next;
        reduceEnergy(MOVE_COST);
    }

    /** Sequence diagram "equip". */
    public void equip(int itemID) {
        Item item = inventory.findItem(itemID);
        if (item == null) return;
        ItemKind k = item.getKind();
        if (k == ItemKind.WEAPON) {
            setWeapon(item);
        } else if (k == ItemKind.ARMOR) {
            setArmor(item);
        }
    }

    public void setWeapon(Item item) { weapon = item; }

    /** 1.1.3b setArmor, with 1.1.3b.1 getShieldBonus and 1.1.3b.2 updateShield inside. */
    public void setArmor(Item item) {
        if (armor == item) return;
        if (armor != null) shield -= armor.getShieldBonus();
        armor = item;
        int s = item.getShieldBonus();
        updateShield(s);
    }

    public void updateShield(int bonus) { shield += bonus; }

    public Inventory getInventory() { return inventory; }
    public Item getWeapon() { return weapon; }
    public Item getArmor() { return armor; }
}
