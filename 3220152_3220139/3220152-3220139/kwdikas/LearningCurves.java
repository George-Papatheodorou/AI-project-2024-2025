import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class LearningCurves {
    
    public static void plotLearning(Bayes bayes, List<String> trainPos, List<String> trainNeg, List<String> testPos, List<String> testNeg, String filename) {
        List<Integer> training = Arrays.asList(500, 1000, 5000, 10000, 25000);

        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("TrainingSize,Precision,Recall,F1\n");// CSV

            for (int size : training) {
                System.out.println("Training with: " + size + "examples");
                
                List<String> subPOS = trainPos.subList(0, Math.min(size, trainPos.size())); //YPOSYNOLA DEDOMENVN
                List<String> subNEG = trainNeg.subList(0, Math.min(size, trainNeg.size()));

                bayes.train(subPOS, subNEG);//ekpaideuoyme gia 500 1000 analoga

                List<Integer> y_true = new ArrayList<>();
                List<Integer> y_provlepsh = new ArrayList<>();

                for (String review : testPos) {
                    y_true.add(1);
                    y_provlepsh.add(bayes.kathgoria(review).equals("Positive") ? 1 : 0);
                }

                for (String review : testNeg) {
                    y_true.add(0);
                    y_provlepsh.add(bayes.kathgoria(review).equals("Positive") ? 1 : 0);
                }

                Map<String, Double> metrics = evaluateM(y_true, y_provlepsh);//
                writer.write(size + "," + metrics.get("Precision") + "," + metrics.get("Recall") + "," + metrics.get("F1") + "\n");
                writer.flush();
                System.out.println("Completed training. Size: " + size);
            }

            System.out.println("CSV file saved" + filename);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Map<String, Double> evaluateM(List<Integer> y_true, List<Integer> y_provlepsh) {
        int TP = 0; //true positives
        int FP = 0; //false positives
        int FN = 0; //false negatives

        for (int i = 0; i < y_true.size(); i++) {
            if (y_true.get(i) == 1 && y_provlepsh.get(i) == 1) {
                TP++;
            } else if (y_true.get(i) == 0 && y_provlepsh.get(i) == 1) {
                FP++;
            } else if (y_true.get(i) == 1 && y_provlepsh.get(i) == 0) {
                FN++;
            }
        }

        double akriveia;// ypologizei
        if (TP + FP == 0) {
            akriveia = 0;
        } else {
            akriveia = (double) TP / (TP + FP);
        }

        double recall; // ypologizei recall
        if (TP + FN == 0) {
            recall = 0;
        } else {
            recall = (double) TP / (TP + FN);
        }

        double f1 = 0;// ypologizei f1
        if (akriveia > 0 && recall > 0) {
            f1 = 2 * (akriveia * recall) / (akriveia + recall);
        }

        System.out.println("DEBUG:" + TP + FP + FN);
        System.out.println("DEBUG:" + akriveia + recall + f1);

        Map<String, Double> metrics = new HashMap<>();
        metrics.put("Precision", akriveia);
        metrics.put("Recall", recall);
        metrics.put("F1", f1);

        return metrics;
    }
}
