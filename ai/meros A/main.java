import java.util.Scanner;

public class main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Dwse arithmo ierapostolwn kai kanibalwn N");
        int N = sc.nextInt();
        System.out.println("Dwse xwrhtikothta varkas M");
        int M = sc.nextInt();
        System.out.println("Dwse megisto arithmo diasxisewn K");
        int K = sc.nextInt();

        state arxiko = new state(N, M, K);

        long arxh = System.currentTimeMillis(); //xronos
        state apotelesma = arxiko.AStar();
        long telos = System.currentTimeMillis(); // xronos

        if (apotelesma == null) {
            System.out.println("Den vrethhke lush");
        } else {
            System.out.println("Arithmos diasxisewn: " + apotelesma.get_vcounter());
            System.out.println("Xronos: " + (telos - arxh) / 1000.0 + " sec");
        }
        sc.close();
    }
}
