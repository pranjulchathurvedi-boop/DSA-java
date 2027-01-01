class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> a=new ArrayList<>();
       int n=s.length();
       int m=p.length();
       int freq[]=new int [26];
       int count[]=new int [26];
      if(n<m)
      {
        return a;
      }
      else
      {
       for(int i=0;i<p.length();i++)
       {
        freq[p.charAt(i)-'a']++;
         count[s.charAt(i)-'a']++;
       }
       if(Arrays.equals(freq,count))
       {
        a.add(0);
       }
       for(int i=m;i<n;i++)
       {
        count[s.charAt(i)-'a']++;
        count[s.charAt(i-m)-'a']--;
        if((Arrays.equals(freq,count)))
        {
            a.add(i-m+1);
        }
        
       }}
       return a;
    }}

