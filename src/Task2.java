public class Task2 {
    public static int sum(int[] arr, int n) {
        if (n == 1) return arr[0];
        return arr[n - 1] + sum(arr, n - 1);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        System.out.println(sum(arr, arr.length));
    }
}