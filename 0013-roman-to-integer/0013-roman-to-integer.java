class Solution {
    public int romanToInt(String s) {int count =0;
        for(int i=0;i<s.length();i++)
    {char ch=s.charAt(i);
        if(ch=='M')
        {
            count+=1000;
            if(i-1>=0&&s.charAt(i-1)=='C')
            {
                count-=200;
            }
        }
        else if(ch=='D')
        {
            count+=500;
             if(i-1>=0&&s.charAt(i-1)=='C')
            {
                count-=200;
            }
        }
        else if(ch=='C')
        {
            count+=100;
             if(i-1>=0&&s.charAt(i-1)=='X')
            {
                count-=20;
            }
        }
        else if(ch=='L')
        {
            count+=50;
             if(i-1>=0&&s.charAt(i-1)=='X')
            {
                count-=20;
            }
        }
        else if(ch=='X')
        {
            count+=10;
             if(i-1>=0&&s.charAt(i-1)=='I')
            {
                count-=2;
            }
        } else if(ch=='V')
        {
            count+=5;
              if(i-1>=0&&s.charAt(i-1)=='I')
            {
                count-=2;
            }
        }
        else
        {
            count+=1;
        }
        


        


        }return count;
        
    }
}