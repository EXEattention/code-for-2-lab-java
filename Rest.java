package att;
import ru.ifmo.se.pokemon.*;

public class Rest extends PhysicalMove{
    public Rest() {
        super(Type.PSYCHIC, 0, 100);
    }
    @Override protected void applySelfEffects(Pokemon pokemon) {
        double maxHP = pokemon.getStat(Stat.HP);
        double currentHP = pokemon.getHP();
        double healAmount = maxHP - currentHP;
        pokemon.setMod(Stat.HP, (int) healAmount);
        Effect.sleep(pokemon);
        Effect restEffect = new Effect().turns(2); 
        pokemon.addEffect(restEffect);
    }
    @Override public String describe() {
        return "использует Rest";
    }
}