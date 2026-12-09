class Solution {
    public boolean isPalindrome(int x) {
        int orginal=x;
        int reverse=0;
        if(x<0)
        return false;
        while(x!=0){
        int l=x%10;
        reverse=(reverse*10)+l;
        x=x/10;
    }
    if(orginal==reverse)
    return true;
    else
    return false;
     }
}