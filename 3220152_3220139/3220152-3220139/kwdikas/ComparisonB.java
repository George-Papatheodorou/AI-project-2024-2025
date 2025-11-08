//kanoume import thn vivliothhkh weka 
import weka.classifiers.bayes.NaiveBayes;
import weka.classifiers.functions.Logistic;
import weka.core.Attribute;
import weka.core.DenseInstance;
import weka.core.Instances;
import java.util.*;


public class ComparisonB {

    public static Instances createDataset(List<int[]> X, List<Integer> y, int num) {// metroph dedomenwn wste na einai katanohtha apo weka
        ArrayList<Attribute> attributes = new ArrayList<>();

        for (int i = 0; i < num; i++) {
            attributes.add( new Attribute("feature" + i));
        }
        
        ArrayList<String> classV = new ArrayList<>(); // class values
        classV.add("Negative");
        classV.add("Positive");
        attributes.add(new Attribute("class", classV));

        Instances dataset = new Instances("Reviews", attributes, X.size());
        dataset.setClassIndex(num);

        for (int i = 0; i < X.size(); i++) {
            double[] values = new double[num + 1];
            for (int j = 0; j < num; j++) {
                values[j] = X.get(i)[j];
            }
            values[num] = y.get(i);
            dataset.add(new DenseInstance(1.0, values));
        }
        return dataset;
    }

    public static void evaluateModel(weka.classifiers.Classifier model, Instances train, Instances test) throws Exception {
        model.buildClassifier(train);// ekpaideysh bayes kai logistics ths weka
        int TP = 0, FP = 0, FN = 0, TN = 0;
        
        for (int i = 0; i < test.numInstances(); i++) {
            double predicted = model.classifyInstance(test.instance(i));
            double actual = test.instance(i).classValue();
            
            if (predicted == 1.0 && actual == 1.0) TP++;
            else if (predicted == 1.0 && actual == 0.0) FP++;
            else if (predicted == 0.0 && actual == 1.0) FN++;
            else TN++;
        }
        
        double accuracy = (double) (TP + TN) / test.numInstances();
        double precision = TP + FP == 0 ? 0 : (double) TP / (TP + FP);
        double recall = TP + FN == 0 ? 0 : (double) TP / (TP + FN);
        double f1 = (precision + recall == 0) ? 0 : 2 * (precision * recall) / (precision + recall);
        
        System.out.println(model.getClass().getSimpleName() + " Accuracy: " + accuracy);
        System.out.println("Precision: " + precision);
        System.out.println("Recall: " + recall);
        System.out.println("F1-score: " + f1);
    }

    public static void main(String[] args) throws Exception {// sygkrinoyme thn dikia mas ylopoihsh me ths weka
        Database db = new Database();
        db.load_reviews();
        db.load_vocabulary(20000, 20000);
        Set<String> vocabulary = db.getVocabulary();
        
        HashMap<String, Integer> vocMap = new HashMap<>();
        int index = 0;
        for (String word : vocabulary) {
            vocMap.put(word, index++);
        }

        List<int[]> X_train = new ArrayList<>();
        List<Integer> y_train = new ArrayList<>();
        for (String review : db.trainPosReviews) {
            X_train.add(Main.convertToFeatureVector(review, vocMap));
            y_train.add(1);
        }
        for (String review : db.trainNegReviews) {
            X_train.add(Main.convertToFeatureVector(review, vocMap));
            y_train.add(0);
        }
        
        List<int[]> X_test = new ArrayList<>();
        List<Integer> y_test = new ArrayList<>();
        for (String review : db.testPosReviews) {
            X_test.add(Main.convertToFeatureVector(review, vocMap));
            y_test.add(1);
        }
        for (String review : db.testNegReviews) {
            X_test.add(Main.convertToFeatureVector(review, vocMap));
            y_test.add(0);
        }

        Instances trainData = createDataset(X_train, y_train, vocabulary.size());
        Instances testData = createDataset(X_test, y_test, vocabulary.size());

        evaluateModel(new NaiveBayes(), trainData, testData);
        evaluateModel(new Logistic(), trainData, testData);
    }
}