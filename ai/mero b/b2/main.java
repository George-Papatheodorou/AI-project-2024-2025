
import java.io.*;
import java.util.*;

public class main {
    public static void main(String[] args) throws IOException {
        BufferedReader r = new BufferedReader(new FileReader("C:/Users/messi/Desktop/sxolh/3o etos/Τεχνητή νοημοσύνη/ai/mero b/b2/αρχειο.txt"));

        Set<kathgorhma> facts = new HashSet<>();
        String line;

        while ((line = r.readLine()) != null && !line.equals("#Rules")) {
            if (!line.startsWith("#") && !line.trim().isEmpty()) {
                facts.add(parsekathgorhma(line.trim()));
            }
        }

        List<Rule> rules = new ArrayList<>();
        while ((line = r.readLine()) != null) {
            if (!line.startsWith("#'") && !line.trim().isEmpty()) {
                String[] merh = line.split("->");
                kathgorhma symp = parsekathgorhma(merh[1].trim());
                List<kathgorhma> proy = new ArrayList<>();

                for (String kat : merh[0].trim().split("\\^")) {
                    proy.add(parsekathgorhma(kat.trim()));
                }
                rules.add(new Rule(symp, proy));
            }
        }
        r.close();

        Scanner sc = new Scanner(System.in);
        System.out.println("Dwse typo pros apodeiksh");
        kathgorhma stoxos = parsekathgorhma(sc.nextLine().trim());

        if (forwardchaining.forwardchaining(rules, facts, stoxos)) {
            System.out.println("Apodeixthhke!");
        } else {
            System.out.println("Den apodeixthhke.");
        }
    }    

    private static kathgorhma parsekathgorhma(String s) {
        int arxh = s.indexOf('(');
        int telos = s.indexOf(')');

        String onoma = s.substring(0, arxh).trim();

        List<String> args = Arrays.asList(s.substring(arxh + 1, telos).trim().split(","))
            .stream().map(String::trim).toList();

        return new kathgorhma(onoma, args);
    }


}
