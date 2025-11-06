package att;
import ru.ifmo.se.pokemon.*;

public class StoneEdge extends PhysicalMove{
    public StoneEdge() {
        super(Type.GROUND, 100, 80);
    }
    @Override protected double calcCriticalHit(Pokemon att, Pokemon def){
        if (Math.random() <= 0.125){
            return 2.0;
        }else{
            return 1.0;
        }
    }
    @Override public String describe() {
        return "использует StoneEdge";
    }
}

