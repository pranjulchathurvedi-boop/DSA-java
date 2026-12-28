class Solution {
    public String longestCommonPrefix(String[] strs) {
        int i=1;String pre=strs[0];int k=pre.length()-1;
        while(i<strs.length)
        {if(strs[i].startsWith(pre))
        {
            i++;
        }
        else
        {
            pre=pre.substring(0,k);
            k--;
        }
        if(pre=="")
        {
            return pre;
        }


        }
        return pre;
        
    }
}