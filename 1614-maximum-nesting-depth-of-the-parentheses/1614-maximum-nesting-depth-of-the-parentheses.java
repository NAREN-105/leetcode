class Solution {
    public int maxDepth(String s) {
    int lef_M=0;
    int max=0;
    for(int i=0;i<s.length();i++)
    {
        if(s.charAt(i)=='(')
        {
            lef_M++;
        }
        else if(s.charAt(i)==')')
        {
            lef_M--;
        }
        if(lef_M>max)
        {
            max=lef_M;
        }
    }   
    return max;
    }
}