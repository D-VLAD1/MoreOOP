import parent.Character;

public class Hobbit extends Character {
    public Hobbit() {
        super(0, 3);
    }

    @Override
    public void kick(parent.Character target) {
        System.out.println("Cry");
    }
}
