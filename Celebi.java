package pok;
import att.*;
import ru.ifmo.se.pokemon.*;


public class Celebi extends Pokemon {
    public Celebi(String name, int level) 
    {
        super(name, level);
        setType(Type.PSYCHIC, Type.GRASS);
        setStats(100, 100, 100, 100, 100, 100);
        this.setMove(new DoubleTeam(), new MagicalLeaf(), new AncientPower(), new DazzlingGleam());
    }
}
