package parent;

import java.util.Random;

public class Noble extends parent.Character {
    public static final Random random = new Random();

    public Noble(int minHp, int maxHp, int minPower, int maxPower) {
        super(random.nextInt(minPower, maxPower), random.nextInt(minHp, maxHp));
    }

    @Override
    public void kick(Character target) {
        target.setHp(target.getPower() - random.nextInt(this.getPower()));
    }
}
