class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] r = new int[n * 2];
        int k= 0;
        for(int i=0;i<n;i++){
            r[k] = nums[i];
            k++;
            r[k] = nums[i+n];
            k++;
        }
        return r;
    }
}