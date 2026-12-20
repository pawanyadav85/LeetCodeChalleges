class Solution {
    public List<List<Integer>> permute(int[] nums) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        boolean[] checks = new boolean[n];
        generate(nums,ans,list,checks);
        return ans;
    }
    private void generate(int[] nums, List<List<Integer>> ans, List<Integer> list, boolean[] checks) {
        int n = nums.length;
        if(list.size() == n){
            List<Integer> copy = new ArrayList<>(list);
            ans.add(copy);
            return;
        }
        for(int i = 0 ;i < n ;i ++){
            if(!checks[i]){
                list.add(nums[i]);
                checks[i] = true;  // backtraking
                generate(nums,ans,list,checks);
                list.remove(list.size() - 1);
                checks[i] = false;     // backtraking
            }
        }
    }
}