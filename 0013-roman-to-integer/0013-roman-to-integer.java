class Solution {
    public int romanToInt(String s) {int count =0;
    int cur=0;
       while(cur<s.length())
       {
        if(cur+1<s.length()&&value(s.charAt(cur))<value(s.charAt(cur+1)))
        { count+=(value(s.charAt(cur+1))-value(s.charAt(cur)));
         cur+=2;

        }else
        {count+=value(s.charAt(cur));
        cur++;

        }
       }return count;}
       int value(char ch)
       {
        if(ch=='M') {
    return 1000;
}
else if(ch=='D') {
    return 500;
}
else if(ch=='C') {
    return 100;
}
else if(ch=='L') {
    return 50;
}
else if(ch=='X') {
    return 10;
}
else if(ch=='V') {
    return 5;
}
else {
    return 1;
}
       }
}