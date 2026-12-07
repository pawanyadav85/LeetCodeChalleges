class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int prefixSum = 0;
        map.put(0,-1);
        for(int i = 0 ; i < nums.length; i++){
            prefixSum += nums[i];
            int remd = prefixSum % k;
            if(map.containsKey(remd)){
                if(i - map.get(remd) >= 2){
                    return true;
                }
            }else{
                map.put(remd,i);
            } 
        }
        return false;
    }
}