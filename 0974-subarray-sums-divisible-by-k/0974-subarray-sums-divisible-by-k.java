class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int prefixSum = 0;
        int count = 0;
        map.put(0,1);
        for(int ele : nums){
            prefixSum += ele;
            int remd = prefixSum % k;
            if(remd < 0){
                remd += k;
            }
            count += map.getOrDefault(remd,0);
            map.put(remd,map.getOrDefault(remd , 0) + 1); 
        }
        return count;
    }
}