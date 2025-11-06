import pok.*;
import ru.ifmo.se.pokemon.*;

public class Main {

    public static void main(String[] args) {
        Battle b = new Battle();
        b.addAlly(new Celebi("Celebi", 5));
        b.addAlly(new Celebi("Celebi", 5));
        b.addAlly(new Porygon("Porygon2", 5));
        b.addFoe(new Porygon("Porygon", 5));
        b.addFoe(new Omastar("Omastar", 5));
        b.addFoe(new PorygonZ("PorygonZ", 5));
        b.go();
    }
}
