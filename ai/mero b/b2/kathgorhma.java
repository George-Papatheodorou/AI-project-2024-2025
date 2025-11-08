

import java.util.List;
//import java.util.ArrayList;
import java.util.Objects;
//import java.util.HashSet;

public class kathgorhma {
    private final String onoma; // px love
    private final List<String> kathgorhmata; // px John

    public kathgorhma(String onoma, List<String> kathgorhmata) {
        this.onoma = onoma;
        this.kathgorhmata = kathgorhmata;
    }

    public String getOnoma() {
        return onoma;
    }

    public List<String> getKathgorhmata() {
        return kathgorhmata;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (object == null || getClass() != object.getClass()) {
            return false;
        }

        kathgorhma kat = (kathgorhma) object;
        return onoma.equals(kat.onoma) && kathgorhmata.equals(kat.kathgorhmata);

    }

    @Override
    public int hashCode() {
        return Objects.hash(onoma, kathgorhmata);
    }

}
