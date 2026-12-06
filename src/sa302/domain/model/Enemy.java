package sa302.domain.model;

public class Enemy extends Character {
    private final String kind;

    public Enemy(String kind, int hp, int str, int shield, int energy) {
        super(hp, str, shield, energy);
        this.kind = kind;
    }

    public String getKind() { return kind; }
}
