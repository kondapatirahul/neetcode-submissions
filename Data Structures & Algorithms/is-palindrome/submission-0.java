class Solution {
    public boolean isPalindrome(String s) {
    String cleanResult = s.toLowerCase().replaceAll("[^a-zA-Z0-9]", ""); 
   // cleanResult.toLowerCase();
    int l=0;
    int r=cleanResult.length()-1;
    while(l<r)
    {
        if(cleanResult.charAt(l)!=cleanResult.charAt(r))
        {
            return false;
        }
        l++;
        r--;
    }
    return true;
    }
}
