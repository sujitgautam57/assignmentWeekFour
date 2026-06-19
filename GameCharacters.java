class GameCharacter {
    String name;

    GameCharacter(String name) {
        this.name = name;
    }

    void attack() {
        System.out.println(name + " attacks with basic move.");
    }
}

class Warrior extends GameCharacter {
    Warrior(String name) {
        super(name);
    }

    void attack() {
        System.out.println(name + " swings a sword for heavy melee damage.");
    }
}

class Archer extends GameCharacter {
    int arrowCount;

    Archer(String name, int arrowCount) {
        super(name);
        this.arrowCount = arrowCount;
    }

    void attack() {
        if (arrowCount > 0) {
            arrowCount = arrowCount - 1;
            System.out.println(name + " shoots an arrow. Arrows left: " + arrowCount);
        } else {
            System.out.println(name + " has no arrows left.");
        }
    }
}

class Mage extends GameCharacter {
    int mana;

    Mage(String name, int mana) {
        super(name);
        this.mana = mana;
    }

    void attack() {
        if (mana >= 10) {
            mana = mana - 10;
            System.out.println(name + " casts a fireball. Mana left: " + mana);
        } else {
            System.out.println(name + " does not have enough mana.");
        }
    }
}

public class GameCharacters {
    public static void main(String[] args) {
        GameCharacter[] characters = new GameCharacter[3];
        characters[0] = new Warrior("Conan");
        characters[1] = new Archer("Legolas", 5);
        characters[2] = new Mage("Merlin", 30);

        for (int i = 0; i < characters.length; i++) {
            characters[i].attack();
        }
    }
}
