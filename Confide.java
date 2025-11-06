package att;
import ru.ifmo.se.pokemon.*;

public class Confide extends StatusMove {
    public Confide() {
        super(Type.NORMAL, 0, 100);
    }
    
    @Override
    protected void applyOppEffects(Pokemon pokemon) {
        int currentStage = (int) pokemon.getStat(Stat.SPECIAL_ATTACK);
        
        if (currentStage > -6) {
            pokemon.setMod(Stat.SPECIAL_ATTACK, -1);
        }
    }
    
    @Override
    protected String describe() {
        return "использует Confide и понижает Special Attack противника";
    }
}