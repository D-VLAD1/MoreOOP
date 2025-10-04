import lotr.Character;

import java.util.Random;

public class Noble extends Character {
    public static final Random random = new Random();

    public Noble(int minHp, int maxHp, int minPower, int maxPower) {
        super(random.nextInt(maxPower - minPower) + minPower,
                random.nextInt(maxHp - minHp) + minHp);
    }

    @Override
    public void kick(Character target) {
        int damage = random.nextInt(this.getPower());
        target.setHp(Math.max(0, target.getHp() - damage));
    }
}
