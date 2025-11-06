package att;
import ru.ifmo.se.pokemon.*;


public class MagicalLeaf extends SpecialMove {
    public MagicalLeaf() {
        super(Type.NORMAL, 60, 100);
    }
    @Override public boolean checkAccuracy(Pokemon att, Pokemon def) {
        return true;
    }
    @Override public String describe() {
        return "использует MagicalLeaf";
    }
    

}

