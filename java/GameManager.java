import lotr.Hobbit;
import lotr.Character;

public class GameManager {
    public void fight(Character c1, Character c2) {
        if (c1 instanceof Hobbit && c2 instanceof Hobbit) {
            System.out.println("Hobbits cannot fight");
        }
        while (c1.getHp() != 0 && c2.getHp() != 0) {
            c1.kick(c2);
            c2.kick(c1);
        }
    }
}
