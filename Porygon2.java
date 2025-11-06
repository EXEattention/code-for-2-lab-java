package pok;
import att.*;
import ru.ifmo.se.pokemon.*;

public class Porygon2 extends Pokemon {
    public Porygon2(String name, int level) 
    {
        super(name, level);
        setType(Type.NORMAL);
        setStats(85,80,90,105,95,60);
        this.setMove(new Thunderbolt(), new Discharge(), new DefenseCurl());
    }
}