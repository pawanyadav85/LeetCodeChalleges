
class Triplats implements Comparable<Triplats>{
    int dist;
    int x;
    int y;
    public Triplats(int dist, int x, int y) {
        this.dist = dist;
        this.x = x;
        this.y = y;
    }
    public int compareTo(Triplats t) {
        return t.dist - this.dist;
    }
}
class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Triplats> pq = new PriorityQueue<>();
        for (int[] ele : points) {
            int x = ele[0], y = ele[1];
            int dist = (x * x) + (y * y);
            pq.add(new Triplats(dist, x, y));
            if (pq.size() > k) {
                pq.remove();
            }
        }
        int[][] ans = new int[k][2];
        for (int i = 0; i < k; i++) {
            Triplats top = pq.remove();
            ans[i][0] = top.x;
            ans[i][1] = top.y;
        }
        return ans;
    }
}