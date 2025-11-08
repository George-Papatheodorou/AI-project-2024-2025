import java.util.*;

public class LogisticRegression {
    private double[] weights; //pinakas varwn
    private double hrate; //rythmos mathhshs η
    private double lambda; //syntelesths omalopoihshs λ
    private int trainingrounds; //epanalhpseis ekppaideyshs

    public LogisticRegression(int featureSize, double hrate, double lambda, int trainingrounds) { //featuresize o arithmos xarakthristikwn
        this.weights = new double[featureSize + 1]; // +1 = bias
        this.hrate = hrate;
        this.lambda = lambda;
        this.trainingrounds = trainingrounds;
        initializeWeights();
    }

    private double sig(double z) { //synarthsh gia na metatroph se pithanothta
        return 1.0 / (1.0 + Math.exp(-z));
    }

    private void initializeWeights() {
        Random random = new Random();
        for (int i = 0; i < weights.length; i++) {
            weights[i] = random.nextGaussian() * 0.01; // mikres tyxaies times
        }
    }

    public void train(List<int[]> X, List<Integer> y) {// ekpaideyei to montelo toy vasth tis pithanothtas
        for (int traininground = 0; traininground < trainingrounds; traininground++ ) { //gia olous tous gyrous
            double totalLoss = 0;
            List<Integer> indices = new ArrayList<>();

            for (int i = 0; i < X.size(); i++) { //gia kathe deigma
                indices.add(i);
            }

            Collections.shuffle(indices);

            for (int i : indices) {
                int[] x = X.get(i); //dianysma
                int l = y.get(i); //etiketa
                double z = weights[0];

                for (int j = 0; j < x.length; j++) {
                    z += weights[j + 1] * x[j];
                }

                double provlepsh = sig(z);
                double sfalma = l - provlepsh;
                totalLoss += -l * Math.log(provlepsh) - (1 - l) * Math.log(1 - provlepsh);
                weights[0] += hrate * sfalma; // gia to bias

                for (int j = 0; j < x.length; j++) {
                    weights[j + 1] += hrate * (sfalma * x[j] - lambda * weights[j + 1]);
                }
            }
            System.out.println("Training Round " + (traininground + 1) + "- Loss: " + totalLoss / X.size());
        }
    }

    public int provlepsh(int[] x) {//provlepsh an mia kritikh einai thetikh h arnhtikh
        double z = weights[0]; //bias
        for (int j = 0; j < x.length; j++) {
            z += weights[j + 1] * x[j];
        }
        if (sig(z) >= 0.5) {
            return 1;
        } else {
            return 0;
        }
    }

    public double evaluate(List<int[]> X_test, List<Integer> y_test) { //vriskei thn ektimhsh ths pithanothtas
        int correct = 0;
        for (int i = 0; i < X_test.size(); i++) {
            int prediction = provlepsh(X_test.get(i));
            if (prediction == y_test.get(i)) {
                correct++;
            }
        }
        return (double) correct / X_test.size(); // Accuracy
    }
}
