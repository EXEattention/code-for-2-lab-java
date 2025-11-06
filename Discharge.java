package att;
import ru.ifmo.se.pokemon.*;


public class Discharge extends SpecialMove {
    
    public Discharge() {
        super(Type.ELECTRIC, 80, 100);
    }
    boolean flag = true;
    @Override protected void applyOppEffects(Pokemon target) {
        
        Type[] targetTypes = target.getTypes();
        for (Type type : targetTypes) {
            if (type == Type.ELECTRIC) {
                flag = false;
            }
        }
        if (flag){   
            if (Math.random()<=0.3){
                Effect.paralyze(target);
            }
        }
    
    }
    @Override protected String describe() {
        String description = "использует Discharge";
        return description;
    }
}