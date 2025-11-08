package b1;
import java.util.List;

public class Rule {
    private final String head;//symperasma
    private final List<String> body;//kanones

    public Rule(String Apotelesma, List<String> Proipotheseis) {
        this.head=Apotelesma;
        this.body = Proipotheseis;
    }

    public String gethead() {
        return head;
    }

    public List<String> getbody() {
        return body;
    }
}
