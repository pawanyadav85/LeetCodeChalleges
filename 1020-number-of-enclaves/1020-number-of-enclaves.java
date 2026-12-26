class Solution {
    public class Pair {
        int row;
        int col;

        public Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    public int numEnclaves(int[][] arr) {
        int m = arr.length;
        int n = arr[0].length;
        Queue<Pair> q = new LinkedList<>();
        for (int j = 0; j < n; j++) {
            if (arr[0][j] == 1) {
                arr[0][j] = -1;
                q.add(new Pair(0, j));
            }
            if (arr[m - 1][j] == 1) {
                arr[m - 1][j] = -1;
                q.add(new Pair(m - 1, j));
            }
        }
        for (int i = 0; i < m; i++) {
            if (arr[i][0] == 1) {
                arr[i][0] = -1;
                q.add(new Pair(i, 0));
            }
            if (arr[i][n - 1] == 1) {
                arr[i][n - 1] = -1;
                q.add(new Pair(i, n - 1));
            }
        }
        while (q.size() > 0) {
            Pair front = q.remove();
            int row = front.row, col = front.col;
            //rotting left
            if (col - 1 >= 0 && arr[row][col - 1] == 1) {
                arr[row][col - 1] = -1;
                q.add(new Pair(row, col - 1));
            }
            //rotting right
            if (col + 1 < n && arr[row][col + 1] == 1) {
                arr[row][col + 1] = -1;
                q.add(new Pair(row, col + 1));
            }
            //rotting up
            if (row - 1 >= 0 && arr[row - 1][col] == 1) {
                arr[row - 1][col] = -1;
                q.add(new Pair(row - 1, col));
            }
            //rotting right
            if (row + 1 < m && arr[row + 1][col] == 1) {
                arr[row + 1][col] = -1;
                q.add(new Pair(row + 1, col));
            }
        }
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (arr[i][j] == 1) {
                    count++;
                }
            }
        }
        return count;
    }
}