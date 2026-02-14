public class MatrixTower extends Tower {

    int[][] matrix; // matrix[tower][disk]
    int n;

    MatrixTower(int t, int n, int[][] matrix) {
        super(t);
        this.n = n;
        this.matrix = matrix;
    }

    void push(int disk) {
        // remove disk from all towers
        for (int i = 1; i <= 3; i++) {
            matrix[i][disk] = 0;
        }
        // place disk on this tower
        matrix[this.t][disk] = 1;
    }

    int pop() {
        // smallest disk is always on top
        for (int d = 1; d <= n; d++) {
            if (matrix[this.t][d] == 1) {
                matrix[this.t][d] = 0;
                return d;
            }
        }
        return -1;
    }
}
