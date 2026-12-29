class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int currMax = 0;
        int currMin = 0;
        int maxSum = 0;
        int minSum = 0;
        for(int ele : nums){
            currMax = Math.max(ele,currMax + ele);
            maxSum = Math.max(currMax,maxSum);
            
            currMin = Math.min(ele,currMin + ele);
            minSum = Math.min(currMin,minSum);
        }
        return Math.max(maxSum,Math.abs(minSum));
    }
}