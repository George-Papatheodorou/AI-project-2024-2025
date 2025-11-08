package b1;
import java.io.*;
import java.util.*;

public class main1 {

    public static boolean Forwardout(List<Rule> rules, Set<String> facts,String type){
        boolean check=true;
        while (check){
            check=false;
            for(Rule rule:rules){
                if (!facts.contains(rule.gethead()) && facts.containsAll(rule.getbody())) {
                    facts.add(rule.gethead());
                    check=true;
                }
            }
        }
        return facts.contains(type);
     }
    public static void main(String[] args) throws IOException {
        String filename ="C:/Users/messi/Desktop/sxolh/3o etos/Τεχνητή νοημοσύνη/ai/mero b/b1/αρχειο1.txt";
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        //diavasma facts
        Set<String> facts = new HashSet<>();
        String line;
        while((line=reader.readLine()) !=null && (!line.equals("#Rules"))){
            if (!line.startsWith("#") && !line.trim().isEmpty()) {
                facts.add(line.trim());
            }
        }
        //exodos facts
        System.out.println("Facts:");
        for(String fact:facts) {
            System.out.println(fact);
        }
        //diavasma rules
        List<Rule> rules = new ArrayList<>();
        while((line=reader.readLine()) !=null){
            if (!line.startsWith("#") && !line.trim().isEmpty()) {
                String[] parts = line.split("->");
                    String head = parts[1].trim();
                    List<String> body = Arrays.asList(parts[0].trim().split("\\^"));
                    rules.add(new Rule(head, body));
            }
        }
        //exodos rules
        System.out.println("---------------------------------\nRules:");
        for(Rule rule:rules) {
            System.out.print(rule.getbody());
            System.out.print(rule.gethead());
            System.out.println();
        }
        reader.close();
        Scanner scanner =new Scanner(System.in);
        System.out.println("---------------------------------");
        System.out.print("Δώσε τον τύπο πρός απόδειξη: ");
        String type = scanner.nextLine();
        boolean result=Forwardout(rules,facts,type);
        System.out.println("Η απάντηση είναι: ");
        System.out.print(result);
        }
    
}
        
        


