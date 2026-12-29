class Solution {
    public String reverseWords(String s) {
       String word = "";
       String s2 = "";
       s = s + " ";

       for(int i = 0; i < s.length(); i++) {
           char ch = s.charAt(i);

           if(Character.isLetterOrDigit(ch)) {
               word = word + ch;
           }
           else {
               if(!word.isEmpty()) {
                   s2 = word + " " + s2;
                   word = "";
               }
           }
       }

       return s2.trim();
    }
}
 