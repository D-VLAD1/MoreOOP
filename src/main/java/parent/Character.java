package parent;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public abstract class Character {
    private int power;
    private int hp;

    public abstract void kick(Character target);

    public boolean isAlive() {
        return hp > 0;
    }
}
