class Solution {
    public String mergeAlternately(String word1, String word2) {
       int i = 0;
       int j = 0;
       String z = "";
       while (i + j < word1.length() + word2.length()){
        if (i < word1.length()){
        z +=word1.charAt(i);
        i++;}
        if (j < word2.length()){
        z+=word2.charAt(j);
        j++;}
       }
       return z;
    }
}
