public class Main {
    public static void main(String[] args) {

        int n = 3;

        // matrix[tower][disk]
        int[][] matrix = new int[4][n + 1];

        // initially all disks on tower 1
        for (int d = 1; d <= n; d++) {
            matrix[1][d] = 1;
        }

        Tower start = new MatrixTower(1, n, matrix);
        Tower help  = new MatrixTower(2, n, matrix);
        Tower end   = new MatrixTower(3, n, matrix);

        HanoiSolver.solve(n, start, help, end);
    }
}
