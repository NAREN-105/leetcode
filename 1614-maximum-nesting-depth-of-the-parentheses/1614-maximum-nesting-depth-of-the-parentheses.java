class Solution {
    public int maxDepth(String s) {
    int lef_M=0;
    int max=0;
    for(int i=0;i<s.length();i++)
    {
        if(s.charAt(i)=='(')
        {
            lef_M++;
            max=Math.max(lef_M,max);
        }
        else if(s.charAt(i)==')')
        {
            lef_M--;
        }
    }   
    return max;
    }
}