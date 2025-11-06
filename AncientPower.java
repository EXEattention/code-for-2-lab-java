package att;
import ru.ifmo.se.pokemon.*;


public class AncientPower extends SpecialMove {
    public AncientPower() {
        super(Type.ROCK, 60, 100);
    }

    @Override
    protected void applySelfEffects(Pokemon pokemon) {
        Effect ancientPowerEffect = new Effect().chance(0.1).turns(-1).stat(Stat.ATTACK, 1).stat(Stat.DEFENSE, 1).stat(Stat.SPECIAL_ATTACK, 1).stat(Stat.SPECIAL_DEFENSE, 1).stat(Stat.SPEED, 1);
        pokemon.addEffect(ancientPowerEffect);
    }

    @Override
    protected String describe() {
        return "использует Ancient Power - 10% шанс повысить все свои характеристики";
    }
}