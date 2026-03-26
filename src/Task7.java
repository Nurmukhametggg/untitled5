public class Task7 {
    static int[][] matrix;
    static int num = 1;

    public static void fill(int top, int bottom, int left, int right) {
        if (top > bottom || left > right) return;

        for (int i = left; i <= right; i++) matrix[top][i] = num++;
        for (int i = top + 1; i <= bottom; i++) matrix[i][right] = num++;
        if (top < bottom)
            for (int i = right - 1; i >= left; i--) matrix[bottom][i] = num++;
        if (left < right)
            for (int i = bottom - 1; i > top; i--) matrix[i][left] = num++;

        fill(top + 1, bottom - 1, left + 1, right - 1);
    }

    public static void main(String[] args) {
        int n = 3;
        matrix = new int[n][n];
        fill(0, n - 1, 0, n - 1);

        for (int[] row : matrix) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }
    }
}