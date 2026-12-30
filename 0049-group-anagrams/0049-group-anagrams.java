class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       HashMap<String ,List<String>> n=new HashMap<>();
       List<String> m=new ArrayList<>();
       List<List<String>> o=new ArrayList<>();
       for(int i=0;i<strs.length;i++)
       { String s=strs[i];
         char ch[]=s.toCharArray();
         Arrays.sort(ch);
         String s1=new String(ch);
         if(n.containsKey(s1))
         {
            n.get(s1).add(strs[i]);
         }
         else
         {
            n.put(s1,new ArrayList<>());
            n.get(s1).add(strs[i]);
         }


       }
       for(List k:n.values())
       { 
        o.add(k);
       }
       return o;
    }
}
