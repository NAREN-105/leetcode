class Solution {
    public int findPermutationDifference(String s, String t) {
    int sum=0;
    for(int i=0;i<s.length();i++)
    {
        char ch=s.charAt(i);
        int ind1=s.indexOf(ch);
        int ind2=t.indexOf(ch);
        sum+=Math.abs(ind1-ind2);
    }
    return sum;    
    }
}