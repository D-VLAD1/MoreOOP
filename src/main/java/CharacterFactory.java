import parent.Character;

import java.util.Random;

public class CharacterFactory {
    private static final Random random = new Random();
    private static final parent.Character[] characters = {new Elf(), new Hobbit(), new King(), new Knight()};

    public Character createCharacter() {
        int idx = random.nextInt(characters.length);
        return characters[idx];
    }
}
