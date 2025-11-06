package pok;
import att.*;
import ru.ifmo.se.pokemon.*;



public class Omanyte extends Pokemon {
    public Omanyte(String name, int level) 
    {
        super(name, level);
        setType(Type.ROCK, Type.WATER);
        setStats(35, 40, 100, 90, 55, 35);
        this.setMove(new Confide(), new MudShot(), new Swagger());
    }
}

