package att;
import ru.ifmo.se.pokemon.*;

public class DazzlingGleam extends SpecialMove {
    public DazzlingGleam() {
        super(Type.FAIRY, 80.0, 100.0);
    }

    protected String describe() {
        return "использует Dazzling Gleam, поражающая всех противников";
    }
}
