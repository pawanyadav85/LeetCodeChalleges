class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int ele : stones) {
            pq.add(ele);
        }
        while (pq.size() >= 2) {
            int top = pq.remove();
            int sTop = pq.remove();
            int Smash = top - sTop;
            if (Smash != 0) {
                pq.add(Smash);
            }
        }
        if(pq.isEmpty()){
           return 0; 
        }else{
            return pq.peek();
        }
    }
}