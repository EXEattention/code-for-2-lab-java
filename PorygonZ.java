package pok;
import att.*;
import ru.ifmo.se.pokemon.*;

public class PorygonZ extends Pokemon {
    public PorygonZ(String name, int level) 
    {
        super(name, level);
        setType(Type.NORMAL);
        setStats(85,80,70,135,75,90);
        this.setMove(new Thunderbolt(), new Discharge(), new DefenseCurl(), new Rest());
    }
}