class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
     String w1="";
     String w2="";
     for(String r:word1)
     {
        w1+=r;
     }
     for(String r:word2)
     {
        w2+=r;
     }
     return w1.equals(w2);
    }
}