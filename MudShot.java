package att;
import ru.ifmo.se.pokemon.*;

public class MudShot extends SpecialMove{
    public MudShot() {
        super(Type.GROUND, 55, 95);
    }
    @Override protected void applyOppEffects(Pokemon target1){
        target1.setMod(Stat.SPEED, -1);
    }
    @Override public String describe() {
        return "использует MudShot";
    }
}

