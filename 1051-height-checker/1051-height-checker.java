class Solution {
    public int heightChecker(int[] arr) {
        int n = arr.length;
        int[] copy = arr.clone();
        Arrays.sort(copy);
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] != copy[i]){
                count ++;
            }
        }
        return count;
    }
}