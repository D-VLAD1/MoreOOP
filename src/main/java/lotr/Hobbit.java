package lotr;

public class Hobbit extends Character {
    public Hobbit() {
        super(0, 3);
    }

    @Override
    public void kick(Character target) {
        System.out.println("Cry");
    }

    @Override
    public String toString() {
        return "lotr.Hobbit{hp=" + getHp() + ", power=" + getPower() +  "}";
    }
}
