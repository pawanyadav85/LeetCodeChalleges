class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;
        int maxSum = Integer.MIN_VALUE;
        int minSum = Integer.MAX_VALUE;
        int currMin = 0;
        int currMax = 0;
        int totalSum = 0;
        for (int ele : nums) {
            currMax = Math.max(ele, currMax + ele);
            maxSum = Math.max(currMax, maxSum);

            currMin = Math.min(ele, currMin + ele);
            minSum = Math.min(currMin, minSum);
            totalSum += ele;

        }
        if (maxSum < 0) {
            return maxSum;
        }
        return Math.max(maxSum, totalSum - minSum);
    }
}