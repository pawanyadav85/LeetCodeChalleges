class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> arr) {
        List<Integer> ans = new ArrayList<>();
        boolean[] a = new boolean[101];
        for(int ele : arr){
            a[ele] = !a[ele];
        }
        for(int i = 0 ; i <= 100;i++ ){
            if(a[i]){
                ans.add(i);
            }
        }
        return ans;
    }
}