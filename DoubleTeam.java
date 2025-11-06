package att;
import ru.ifmo.se.pokemon.*;


public class DoubleTeam extends StatusMove {
    @Override protected String describe() {
        String description = "использует Double Team";
        return description;
    }
    public DoubleTeam() {
        super(Type.NORMAL, 0, 100);
    }
    
    @Override public void applySelfEffects(Pokemon pokemon) {
        int currentMod = (int) pokemon.getStat(Stat.EVASION);
        if (currentMod < 6) {
            pokemon.setMod(Stat.EVASION, currentMod + 1);
        }
    }
}

