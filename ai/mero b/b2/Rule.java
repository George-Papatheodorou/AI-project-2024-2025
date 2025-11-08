
import java.util.List;


public class Rule {
    private final kathgorhma symperasma; // px Loves(John,x)
    private final List<kathgorhma> proypotheseis; // px Loves(Orestis, x) ∧ Friend(x, Giwrgos)

    public Rule(kathgorhma symperasma, List<kathgorhma> proypotheseis) {
        this.symperasma = symperasma;
        this.proypotheseis = proypotheseis;
    }

    public List<kathgorhma> getProypotheseis() {
        return proypotheseis;
    }

    public kathgorhma getSymperasma() {
        return symperasma;
    }

}
