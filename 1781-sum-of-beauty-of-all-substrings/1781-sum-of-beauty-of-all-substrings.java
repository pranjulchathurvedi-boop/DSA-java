class Solution {
    public int beautySum(String s) {
        int sum=0;
       
        for(int i=0;i<s.length();i++)
        {
             int []pre=new int[26];
             int max=0;
             for(int j=i;j<s.length();j++)
             {
                pre[s.charAt(j)-'a']++;
                max=Math.max(max,pre[s.charAt(j)-'a']);
                int min=Integer.MAX_VALUE;
                for(int k=0;k<26;k++)
                {if(pre[k]>0)
                {                    min=Math.min(min,pre[k]);
                }
             }
             sum+=max-min;
           
        }
        }
        return sum;
    }
}