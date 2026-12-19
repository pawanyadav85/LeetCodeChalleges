class Solution {
    public int shipWithinDays(int[] arr, int d) {
        int sum = 0;
        int max = Integer.MIN_VALUE;
        for(int ele : arr){
            max = Math.max(ele,max);
            sum += ele;
        }
        int lo = max , hi = sum;
        int ans = 0 ;
        while(lo <= hi){
            int mid = lo + (hi - lo)/2;
            if(possible(mid,arr) <= d){
                hi = mid -1;
                ans = mid;
            }else{
                lo = mid + 1;
            }
        }
        return ans;
    }
    public int possible( int mid , int[] arr){
        int days = 1;
        int c = mid;
        for(int ele : arr){
            if(c >= ele){
                c -= ele;
            }else{
                days++;
                c = mid - ele;
            }
        }
        return days;
    }
}