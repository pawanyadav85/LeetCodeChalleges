class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        for(int i = 0 ;i < n ;i ++){
            int leftSum = 0;
            for(int j = 0 ; j < i ;j++){
                leftSum += nums[j];
            }
            int rightSum = 0;
            for(int k = i + 1 ; k < n ; k++){
                rightSum += nums[k];
            }
            if(rightSum == leftSum){
                return i;
            }
        }
        return -1;
    }
}