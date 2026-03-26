import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int input = sc.nextInt();
        int n = input / 10;
        int k = input % 10;

        generate(n, k, "");
    }


    public static void generate(int n, int k, String result) {
        if (n == 0) {
            System.out.println(result);
            return;
        }

        for (int i = 1; i <= k; i++) {
            generate(n - 1, k, result + i);
        }
    }
}