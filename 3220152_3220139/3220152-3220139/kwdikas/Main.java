import java.util.*;
//commit
public class Main {
    public static void main(String[] args) {
        //fortwnw dedomena
        Database db = new Database();
        db.load_reviews();
        //leksilogio
        int n = 20000; //syxnes
        int k = 20000; //spanies
        int m = 10000; //plhroforiako kerdos
        db.load_vocabulary(n, k);
        
        Set<String> voc = db.getVocabulary();
        System.out.println("Voc size: " + voc.size());

        //BAYES

        Bayes bayes = new Bayes(voc);
        bayes.train(db.trainPosReviews, db.trainNegReviews);
        
        int swsta = 0;
        int total = db.testPosReviews.size() + db.testNegReviews.size();

        for (String review : db.testPosReviews) {
            String predict = bayes.kathgoria(review);
            if (predict.equals("Positive")) {
                swsta++;
            }
        }

        for (String review : db.testNegReviews) {
            String predict = bayes.kathgoria(review);
            if (predict.equals("Negative")) {
                swsta++;
            }
        }

        double akriveia = (double) swsta / total;
        System.out.println("Akriveia: " + akriveia);

        //TELOS BAYES

        //KAMPYLES

        String filename = "bayes_curves.csv";
        LearningCurves.plotLearning(bayes, db.trainPosReviews, db.trainNegReviews, db.testPosReviews, db.testNegReviews, filename);

        //TELOS KAMPYLES


        HashMap<String, Integer> vocc = new HashMap<>();
        int index = 0;
        for (String word: voc) {
            vocc.put(word, index++);
        }
        System.out.println("OK1");
        Map<String, Integer> finvocabulary = db.final_vocabulary(vocc, m);
        System.out.println("OK2");
        HashMap<String, Integer> finalVocabulary = new HashMap<>(finvocabulary);
        System.out.println("Final Vocabulary size: " + finalVocabulary.size());
        
        //kritikes se dianysmata
        
        List<int[]> X_train = new ArrayList<>();
        List<Integer> y_train = new ArrayList<>();

        for (String review: db.trainPosReviews) {
            X_train.add(convertToFeatureVector(review, finalVocabulary));
            y_train.add(1);
        }

        for (String review: db.trainNegReviews) {
            X_train.add(convertToFeatureVector(review, finalVocabulary));
            y_train .add(0);
        }

        List<int[]> X_test = new ArrayList<>();
        List<Integer> y_test = new ArrayList<>();

        for (String review : db.testPosReviews) {
            X_test.add(convertToFeatureVector(review, finalVocabulary));
            y_test.add(1);
        }

        for (String review : db.testNegReviews) {
            X_test.add(convertToFeatureVector(review, finalVocabulary));
            y_test.add(0);
        }

        //logisticregression
        LogisticRegression model = new LogisticRegression(m, 0.01, 0.01, 100);
        model.train(X_train, y_train);

        //aksiologhsh
        double accuracy = model.evaluate(X_test, y_test);
        System.out.println("Test Accuracy: " + accuracy);

    }

    public static int[] convertToFeatureVector(String review, HashMap<String, Integer> vocabulary) {
        int[] featureVector = new int[vocabulary.size()];
        for (String word : review.split("\\s+")) {
            Integer index = vocabulary.get(word);
            if (index != null) {
                featureVector[index] = 1;
            }
        }
        return featureVector;
    }

    
}

