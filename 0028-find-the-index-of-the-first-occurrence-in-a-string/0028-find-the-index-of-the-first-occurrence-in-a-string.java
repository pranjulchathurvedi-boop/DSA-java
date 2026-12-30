class Solution {
    public int strStr(String haystack, String needle) {
        int n=needle.length();int i=0;
        while(n<=haystack.length())
        {
            if(needle.equals(haystack.substring(i,n)))
            {
                return i;
            }
            else
            {
                i++;
                n++;

            }
        }
        return -1;
       
    }
}