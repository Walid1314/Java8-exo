package exoGladiator;

public class Gladiator {
    private String name;
    private int HP, strength;

    public Gladiator(String name, int HP, int strength){
        this.name = name;
        this.HP = HP;
        this.strength = strength;
    }

    public void attack(Gladiator enemy) {
        enemy.takeDamage(this.strength);
    }

    private void takeDamage(int damagePointFromEnemy) {
        HP -= damagePointFromEnemy;
    }

    public String getName() {
        return name;
    }

    public int getHP() {
        return HP;
    }

    public int getStrength() {
        return strength;
    }

    public boolean isAlive() {
        return HP > 0;
    }

    @Override
    public String toString() {
        return name+" lui reste "+(HP < 0 ? 0 : HP)+" point de vie";
    }
}

