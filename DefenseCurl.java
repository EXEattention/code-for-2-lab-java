package att;
import ru.ifmo.se.pokemon.*;


public class DefenseCurl extends SpecialMove {
    public DefenseCurl() {
      super(Type.NORMAL, 0, 0);
    }
    @Override protected void applySelfEffects(Pokemon self){
        self.setMod(Stat.DEFENSE, 1);
    } 
    protected String describe() {
      return "использует DefenseCurl";
    }
}