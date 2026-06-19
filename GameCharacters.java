class GameCharacter {
    protected String name;
    protected int health;
    
    public GameCharacter(String name, int health) {
        this.name = name;
        this.health = health;
    }
    
    public void attack() {
        System.out.println(name + " attacks!");
    }
    
    public String getName() {
        return name;
    }
    
    public int getHealth() {
        return health;
    }
}
class Warrior extends GameCharacter {
    private int meleeDamage;
    
    public Warrior(String name, int health, int meleeDamage) {
        super(name, health);
        this.meleeDamage = meleeDamage;
    }
    
    @Override
    public void attack() {
        System.out.println(name + " (Warrior) swings greatsword for " + meleeDamage + " melee damage!");
        System.out.println("⚔️ *Slash!*");
    }
}
class Archer extends GameCharacter {
    private int arrowCount;
    
    public Archer(String name, int health, int arrowCount) {
        super(name, health);
        this.arrowCount = arrowCount;
    }
    
    @Override
    public void attack() {
        if (arrowCount > 0) {
            System.out.println(name + " (Archer) fires an arrow! Remaining arrows: " + (arrowCount - 1));
            System.out.println("🏹 *Twang!*");
            arrowCount--;
        } else {
            System.out.println(name + " (Archer) is out of arrows!");
        }
    }
}

class Mage extends GameCharacter {
    private int mana;
    
    public Mage(String name, int health, int mana) {
        super(name, health);
        this.mana = mana;
    }
    
    @Override
    public void attack() {
        if (mana >= 10) {
            System.out.println(name + " (Mage) casts a fireball for 25 magic damage! Mana: " + (mana - 10));
            System.out.println("🔥 *Fireball!*");
            mana -= 10;
        } else {
            System.out.println(name + " (Mage) needs more mana!");
        }
    }
}

public class GameCharacters {
    public static void main(String[] args) {
        GameCharacter[] characters = {
            new Warrior("Aragorn", 100, 30),
            new Archer("Legolas", 80, 20),
            new Mage("Gandalf", 90, 50)
        };
        
        System.out.println("⚔️ Game Character Battle ⚔️\n");
        
        for (GameCharacter character : characters) {
            character.attack();
            System.out.println();
        }
        
        System.out.println(" Multiple Attacks \n");
        for (int i = 0; i < 3; i++) {
            System.out.println("Round " + (i + 1) + ":");
            for (GameCharacter character : characters) {
                character.attack();
            }
            System.out.println();
        }
    }
}