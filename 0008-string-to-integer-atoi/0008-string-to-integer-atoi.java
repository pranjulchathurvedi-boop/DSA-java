class Solution {
    public int myAtoi(String s) {
        s=s.trim();
        int i=0;
        int sign=1;
        long num=0;
        if(s.length()==0)
        {
            return 0;
        }
        else if(s.charAt(i)=='-')
        { sign=-1;
            i++;
        }
        else if(s.charAt(i)=='+')
        {
            sign=1;
            i++;
        }
        while(i<s.length()&&Character.isDigit(s.charAt(i)))
        {
            int digit=s.charAt(i)-'0';
            num=num*10+digit;
            if(sign*num>Integer.MAX_VALUE)
            {
                return Integer.MAX_VALUE;
            }
            else if(sign*num<Integer.MIN_VALUE)
            {
                return Integer.MIN_VALUE;
            }
            i++;
        }
        num=sign*num;
        return(int)num;
    }}