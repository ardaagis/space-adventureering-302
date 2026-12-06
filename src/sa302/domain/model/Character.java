package sa302.domain.model;

/** {abstract} Character – shared stats of Hero and Enemy (design class diagram B). */
public abstract class Character {
    protected int hp;
    protected int str;
    protected int shield;
    protected int energy;

    protected Character(int hp, int str, int shield, int energy) {
        this.hp = hp; this.str = str; this.shield = shield; this.energy = energy;
    }

    public void reduceEnergy(int amount) { energy = Math.max(0, energy - amount); }

    public void receiveDamage(int amount) { hp = Math.max(0, hp - Math.max(0, amount - shield)); }

    public int getHp() { return hp; }
    public int getStr() { return str; }
    public int getShield() { return shield; }
    public int getEnergy() { return energy; }
}
