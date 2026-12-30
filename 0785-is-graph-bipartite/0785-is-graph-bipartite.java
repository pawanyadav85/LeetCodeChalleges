class Solution {
    public boolean isBipartite(int[][] graph) {
      int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);
        for (int i = 0; i < n; i++) {
            if (color[i] == -1) {
                if (!bfs(i, color, graph)) {
                    return false;
                }
            }
        }
        return true;
    }
    private boolean bfs(int src, int[] color, int[][] graph) {
        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        color[src] = 0;
        while (!q.isEmpty()) {
            int vertex = q.remove();
            for (int ele : graph[vertex]) {
                if (color[ele] == -1) {
                    color[ele] = 1 - color[vertex];
                    q.add(ele);
                } else if (color[ele] == color[vertex]) {
                    return false;
                }
            }
        }
        return true;
    }
}