import java.util.List;
import java.util.HashSet;
import java.util.Set;


public class forwardchaining {
    public static boolean forwardchaining(List<Rule> rules, Set<kathgorhma> facts, kathgorhma stoxos) {
        Set<kathgorhma> synolo = new HashSet<>();

        boolean neafacts;

        do {
            neafacts = false;
            for (Rule rule : rules) {
                if (!synolo.contains(rule.getSymperasma()) && facts.containsAll(rule.getProypotheseis())) {

                    facts.add(rule.getSymperasma());
                    synolo.add(rule.getSymperasma());
                    neafacts = true;

                    System.out.println("Phrame: " + rule.getSymperasma());
                }

                if (facts.contains(stoxos)) {
                    return true;
                }
            }
        } while (neafacts);

        return facts.contains(stoxos);

    }
}
