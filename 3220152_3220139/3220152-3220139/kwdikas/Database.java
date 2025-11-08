import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Database{
    private final String TRAINING_P = "C:\\Users\\messi\\Desktop\\sxolh\\3o etos\\Τεχνητή νοημοσύνη\\aclImdb_v1\\aclImdb\\train\\pos";//PATH GIA EKPAIDEYSH THETIKA
    private final String TRAINING_N = "C:\\Users\\messi\\Desktop\\sxolh\\3o etos\\Τεχνητή νοημοσύνη\\aclImdb_v1\\aclImdb\\train\\neg" ;//PATH GIA EKPAIDEYSH ARNHTIKA
    private final String TEST_P = "C:\\Users\\messi\\Desktop\\sxolh\\3o etos\\Τεχνητή νοημοσύνη\\aclImdb_v1\\aclImdb\\test\\pos" ;//PATH GIA TEST THETIKA
    private final String TEST_N = "C:\\Users\\messi\\Desktop\\sxolh\\3o etos\\Τεχνητή νοημοσύνη\\aclImdb_v1\\aclImdb\\test\\neg" ;//PATH GIA TEST ARNHTIKA 
    /*private final String TEST_N = "C:\\Users\\orest\\Desktop\\aclImdb_v1\\aclImdb\\test\\neg";
    private final String TEST_P = "C:\\Users\\orest\\Desktop\\aclImdb_v1\\aclImdb\\test\\pos";
    private final String TRAINING_N = "C:\\Users\\orest\\Desktop\\aclImdb_v1\\aclImdb\\train\\neg";
    private final String TRAINING_P = "C:\\Users\\orest\\Desktop\\aclImdb_v1\\aclImdb\\train\\pos";*/


    List<String> trainPosReviews ;
    List<String> trainNegReviews ;
    List<String> testPosReviews ;
    List<String> testNegReviews ; 
    private Set<String> vocabulary = new HashSet<>();


    public List<String> load(String directoryPath) throws IOException {//DHMIOYRGOYME LISTES GIA TA ANALOGA REVIEWS
        List<String> reviews = new ArrayList<>();
        Files.walk(Paths.get(directoryPath))//DIATREXEIA OLA TA ARXEIA
            .filter(Files::isRegularFile)  // MONO KANONIKA ARXEIA
            .forEach(filePath -> {// GIA KATHE ARXEIO
                try {
                    String content = new String(Files.readAllBytes(filePath));// DIAVAZEI PERIOXOMENO
                    String processedContent = content.replaceAll("[^a-zA-Z ]", " ").toLowerCase();//AFAIREI TOY APARAITHTOYTS XARAKTHRES
                    reviews.add(processedContent);//PROSTHETH STHN LISTA TO REVIEW

                } catch (IOException e) {
                    e.printStackTrace();
                }

            });
           return reviews; 
        
    }
    public void load_reviews(){
        try{
        this.trainPosReviews = load(TRAINING_P);
        this.trainNegReviews = load(TRAINING_N);
        this.testPosReviews = load(TEST_P);
        this.testNegReviews = load(TEST_N);
        System.out.println("Loaded " + trainPosReviews.size() + " positive training reviews.");
        System.out.println("Loaded " + trainNegReviews.size() + " negative training reviews.");
        System.out.println("Loaded " + testPosReviews.size() + " positive test reviews.");
        System.out.println("Loaded " + testNegReviews.size() + " negative test reviews.");

        }catch(IOException e) {
            e.printStackTrace();
        }
    }
    public void vocabulary(List<String> reviews,int n,int k) {
        Map<String, Integer> wordCounts = new HashMap();
        Set<String> stopwords = new HashSet<>(Arrays.asList("is", "in", "the", "of", "and", "a", "to", "it", "on", "with", "as", "this", "for", "was", "but", "by", "that", "at", "it"));


        for (String review : reviews) {// PERNAEI THN LISTA ME TA REVIEWS
            String[] words = review.split("\\s+");//
            for (String word : words) {
                if (!stopwords.contains(word)) { 
                    wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);//METRAEI POSES FORE YPARXEI KATHE LESXH SE ENA REVIEW
                }
            }
        }
        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(wordCounts.entrySet());//array list gia na tis taxinomisoyme vash syxnolhthas
        sorted.sort(Map.Entry.comparingByValue());//taaxynomhsh

        sorted = sorted.subList(n, sorted.size() - k);//dioxnei ta n kai k pio spanies kai syxnes

        

        for (Map.Entry<String, Integer> entry : sorted) {
            vocabulary.add(entry.getKey());
        }
        
    }
    public void load_vocabulary(int n,int k){
        vocabulary(trainPosReviews, n,k);
        vocabulary(trainNegReviews, n,k);
        System.out.println("Vocabulary size: " + vocabulary.size());
    }
    public Map<String,Integer> final_vocabulary(HashMap<String,Integer> vocabulary,int m){
        HashMap<String, Double> informationGain = new HashMap<>();
        int totalReviews = trainPosReviews.size() + trainNegReviews.size();

        double pososto_p=trainPosReviews.size()/totalReviews;
        double pososto_n=trainNegReviews.size()/totalReviews;
        double h = -pososto_p * log(pososto_p) - pososto_n* log(pososto_n);

        List<Set<String>> posReviewSets = new ArrayList<>();
        List<Set<String>> negReviewSets = new ArrayList<>();

        for (String review : trainPosReviews) {
            posReviewSets.add(new HashSet<>(Arrays.asList(review.split("\\s+"))));
        }
        for (String review : trainNegReviews) {
            negReviewSets.add(new HashSet<>(Arrays.asList(review.split("\\s+"))));
        }

        for (String lexi : vocabulary.keySet()) {// metraei posa reviews exoyn thn kathe thetikh kai arnhtikh kai posa den thn exoyn antistoixa
            int reviews_me_lexh_postive = 0;
            int reviews_xwris_lexh_positive = 0;
            int reviews_me_lexh_negative = 0;
            int reviews_xwris_lexh_negative = 0;
        
            for (Set<String> reviewSet : posReviewSets) {
                if (reviewSet.contains(lexi)) {
                    reviews_me_lexh_postive++;
                } else {
                    reviews_xwris_lexh_positive++;
                }
            }
            for (Set<String> reviewSet : negReviewSets) {
                if (reviewSet.contains(lexi)) {
                    reviews_me_lexh_negative++;
                } else {
                    reviews_xwris_lexh_negative++;
                }
            }
        
        
            int sum_me_lexh= reviews_me_lexh_postive + reviews_me_lexh_negative;//posa reviews poy exoyn thn lexh
            int sum_xwris_lexh= reviews_xwris_lexh_positive + reviews_xwris_lexh_negative;//posa poy den thn exoyn


            double entropia_word = entropy(reviews_me_lexh_postive , reviews_me_lexh_negative);// entropia gia ta thetika review kai arnhtika pou periexoyn thn lexh
            double entropia_notword = entropy(reviews_xwris_lexh_positive ,reviews_xwris_lexh_negative);//entropia ta review poy den periexoyn thn lexh
            
            double pososto_lexhs = (double) sum_me_lexh / totalReviews;//pososto ton reviews poy exei lexh
            double pososto_oxi_lexhs = (double) sum_xwris_lexh / totalReviews;//poy den exei thn lexh

            double information_gain = h - pososto_lexhs * entropia_word - pososto_oxi_lexhs * entropia_notword;//ypologismos synoliko information gain
            informationGain.put(lexi, information_gain);// prosthikh sto map synoliko gain
            
        }  
        List<Map.Entry<String, Double>> sorted = new ArrayList<>(informationGain.entrySet());//lexeis sortarismenes vash tou informaition gain
        sorted.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));//taxinomisi
        
        Map<String, Integer> finalVocabulary = new LinkedHashMap<>();
        for (int i = 0; i < Math.min(m, sorted.size()); i++) {
            finalVocabulary.put(sorted.get(i).getKey(), i); // apothikeusi m ipsiloteron information gain leksewn
        }

        return finalVocabulary;
    }

    public static double entropy(int thetikes, int arnhtikes) {
        if (thetikes + arnhtikes == 0 || thetikes == 0 || arnhtikes == 0) {
            return 0;  //synarthsh gia ta sfalmata
        }
        double p_pos = thetikes / (thetikes + arnhtikes);
        double p_neg = arnhtikes / (thetikes + arnhtikes);
        return -p_pos * log(p_pos) - p_neg * log(p_neg);
    }
    
    public static double log(double x) {
        if (x == 0) {
            return 0;
        }
        return Math.log(x) / Math.log(2);
    }

    public Set<String> getVocabulary() {
        return vocabulary;
    }
}
    
