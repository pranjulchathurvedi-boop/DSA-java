class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> a=new ArrayList<>();
        int c=p.length();int i=0;
        char[]ch=p.toCharArray();
        Arrays.sort(ch);
        String l=new String(ch);
       while(c<=s.length())
       {
String s2=s.substring(i,c);
char ch1[]=s2.toCharArray();
Arrays.sort(ch1);
s2=new String(ch1);
if(l.equals(s2))
{a.add(i);

}
i++;
c++;
       }
       return a;
        
    }
}