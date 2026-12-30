class Solution {
    public int lengthOfLongestSubstring(String s) {
    int n=s.length();String l="";int max=Integer.MIN_VALUE;
    for(int i=0;i<n;i++)
    {
        char ch=s.charAt(i);
        if(l.indexOf(ch)==-1)
        {
            l=l+ch;
        }
        else
        {if(l.length()>max)
        {
            max=l.length();
           
        } int k=l.indexOf(ch);
            l=l.substring(k+1)+ch;


        }

    }
    if(l.length()>max)
        {
            max=l.length();
           
        }
    return max;
        
    }
}