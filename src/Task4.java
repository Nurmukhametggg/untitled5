import java.util.Scanner;

public class Task4 {
    public static int powerSum(int b, int n) {
        if (n == 0) return 1;
        return (int)Math.pow(b, n) + powerSum(b, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Scanner pc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = pc.nextInt();
        System.out.println(powerSum(b, n));
    }
}