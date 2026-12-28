class Solution {
    public class Pair {
        int row;
        int col;

        public Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    public int[][] updateMatrix(int[][] arr) {

        int m = arr.length;
        int n = arr[0].length;
        int[][] ans = new int[m][n];
        Queue<Pair> q = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            Arrays.fill(ans[i], -1);
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (arr[i][j] == 0) {
                    q.add(new Pair(i, j));
                    ans[i][j] = 0;
                }
            }
        }

        while (q.size() > 0) {
            Pair front = q.remove();
            int row = front.row, col = front.col;
            //rotting left
            if (col - 1 >= 0 && arr[row][col - 1] == 1 && ans[row][col - 1] == -1) {
                ans[row][col - 1] = ans[row][col] + 1;
                q.add(new Pair(row, col - 1));
            }
            //rotting right
            if (col + 1 < n && arr[row][col + 1] == 1 && ans[row][col + 1] == -1) {
                ans[row][col + 1] = ans[row][col] + 1;
                q.add(new Pair(row, col + 1));
            }
            //rotting up
            if (row - 1 >= 0 && arr[row - 1][col] == 1 && ans[row - 1][col] == -1) {
                ans[row - 1][col] = ans[row][col] + 1;
                q.add(new Pair(row - 1, col));
            }
            //rotting down
            if (row + 1 < m && arr[row + 1][col] == 1 && ans[row + 1][col] == -1) {
                ans[row + 1][col] = ans[row][col] + 1;
                q.add(new Pair(row + 1, col));
            }
        }
        return ans;
    }
}