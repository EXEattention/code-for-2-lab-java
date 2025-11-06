package pok;
import att.*;
import ru.ifmo.se.pokemon.*;

public class Omastar extends Pokemon {
    public Omastar(String name, int level) 
    {
        super(name, level);
        setType(Type.ROCK, Type.WATER);
        setStats(70, 60, 125, 115, 70, 55);
        this.setMove(new Confide(), new MudShot(), new Swagger(),new StoneEdge());
    }
}
