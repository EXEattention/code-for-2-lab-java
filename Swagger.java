package att;
import ru.ifmo.se.pokemon.*;


public class Swagger extends StatusMove{
    public Swagger(){
        super(Type.NORMAL, 0, 85);
    }
    @Override public void applyOppEffects(Pokemon target){
        int spdAttachTarget = (int) target.getStat(Stat.ATTACK);
        if (spdAttachTarget < 6){
            spdAttachTarget += 2;
            target.setMod(Stat.ATTACK, spdAttachTarget);
            Effect.confuse(target);
        }
    }
    @Override public String describe() {
        return "использует Swagger";
    }
}
