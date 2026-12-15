class Solution {
    public int findNumbers(int[] nums) {
        int c=0;
       for(int val:nums){
            
            
               int dc=(int)Math.log10(val)+1;
                c+=dc%2==0?1:0;
            
       } 
       return c;
    }
}