class Solution {
    public boolean isAnagram(String s, String t) {
        int freq[]=new int[26];
       // int freq1[]=new int[26];
        if(s.length()!=t.length())
        {
            return false;
        }
        for(int i=0;i<s.length();i++)
        {
            int ch=s.charAt(i)-'a';
            int ch1=t.charAt(i)-'a';
            freq[ch]++;
            freq[ch1]--;
            
        }
        for(int i=0;i<26;i++)
        {
            if(freq[i]!=0)
            {
                return false;
            }
        }
        return true;
    }   
}
