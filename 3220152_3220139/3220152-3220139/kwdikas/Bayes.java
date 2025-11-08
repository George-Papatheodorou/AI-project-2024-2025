import java.util.*;

public class Bayes {
    private Map<String, Integer> wordsPos;//lista gia thetikes
    private Map<String, Integer> wordsNeg;//lista arnhtikes
    private int totalPos;
    private int totalNeg;
    private int totalReviewsPos;
    private int totalReviewsNeg;
    private Set<String> vocabulary;
    private double laplace = 1.0;

    public Bayes(Set<String> vocabulary) {
        this.vocabulary = vocabulary;
        this.wordsPos = new HashMap<>();
        this.wordsNeg = new HashMap<>();
        this.totalPos = 0;
        this.totalNeg = 0;
        this.totalReviewsPos = 0;
        this.totalReviewsNeg = 0;
    }

    public void train(List<String> positives, List<String> negatives) {
        this.totalReviewsPos = positives.size();
        this.totalReviewsNeg = negatives.size();

        for (String review : positives) {// vriskw poses fores xrhsimopoieite kathe lexh gia thetika
            String[] words = review.split("\\s+");
            for (String word : words) {
                if (vocabulary.contains(word)) {
                    wordsPos.put(word, wordsPos.getOrDefault(word, 0) + 1);
                    totalPos++;
                }
            }
        }

        for (String review : negatives) {//vriskw poses fores xrhsimopoieite kathe lexh gia thetika
            String[] words = review.split("\\s+");
            for (String word : words) {
                if (vocabulary.contains(word)) {
                    wordsNeg.put(word, wordsNeg.getOrDefault(word, 0) + 1);
                    totalNeg++;
                }
            }
        }
    }

    public String kathgoria(String review) {//
        String[] words = review.split("\\s+");
        double logProbPos = Math.log((double) totalReviewsPos / (totalReviewsPos + totalReviewsNeg));//logaritmikos typos thetika
        double logProbNeg = Math.log((double) totalReviewsNeg / (totalReviewsPos + totalReviewsNeg));//gia arnhtika

        for(String word : words) {
            if (vocabulary.contains(word)) {// mesw vrikw ama einai thetiko h arnhtiko to review
                logProbPos += Math.log((wordsPos.getOrDefault(word, 0) + laplace) / (totalPos + vocabulary.size()));
                logProbNeg += Math.log((wordsNeg.getOrDefault(word, 0) + laplace) / (totalNeg + vocabulary.size()));  
            }
        }
        if (logProbPos > logProbNeg) {
            return "Positive";
        } else {
            return "Negative";
        }
    }
}
