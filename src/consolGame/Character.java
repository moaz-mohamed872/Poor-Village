package consolGame;

public class Character extends Randoms{
    private final char type;
    /*
     h -> hostile
     w -> wizzard
     K -> knite
     a -> archer
    */
    private int health = 0;
    private int damage = 0;
    private String name = "";
    private boolean alive = true;

    Character(char type){
        this.type = type;
        if (this.type == 'h'){
            String [] names = {"Skeleton", "Goblin", "Demon"};
            this.name = names[Randoms.randomNumber(2)];
        }
        setDamage();
        setHealth();
        this.alive = true;
    }

    public String getName() {
        return name;
    }

    public char getType() {
        return type;
    }

    public int getHealth() {
        return Math.max(health, 0);
    }

    public int getDamage() {
        return damage;
    }

    public int getRandomDamage() {
        if(!(type == 'h'))
            return randomNumber(damage, damage+20);
        else
            return Randoms.randomNumber(10,30);
    }

    public void setDamage() {
        switch (this.type) {
            case 'w' -> this.damage = 30;
            case 'k' -> this.damage = 20;
            case 'a' -> this.damage = 15;
            case 'h' -> this.damage = Randoms.randomNumber(10, 30);
        }
    }

    public void setHealth() {
        switch (this.type) {
            case 'w' -> this.health = 60;
            case 'k' -> this.health = 100;
            case 'a' -> this.health = 120;
            case 'h' -> this.health = Randoms.randomNumber(60, 120);
        }
    }

    public boolean isAlive() {
        return alive;
    }

    public void tackDamage(int takenDamage) {
        this.health -= takenDamage;
        if (health <= 0)
            alive = false;
    }
}
