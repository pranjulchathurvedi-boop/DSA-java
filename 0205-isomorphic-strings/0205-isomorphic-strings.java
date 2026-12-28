class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character,Character> l1=new HashMap<>();
         HashMap<Character,Character> l2=new HashMap<>();
        
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            char ch1=t.charAt(i);
            if(l1.containsKey(ch)&&l1.get(ch)!=ch1)
            {
                return false;

            }
            if(l2.containsKey(ch1)&&l2.get(ch1)!=ch)
            {
                return false;
                
            }
            l1.put(ch,ch1);
            l2.put(ch1,ch);
        
    }
    return true;}}
