class Solution {
    public String truncateSentence(String s, int k) {
        String wor[] = s.split(" ");
        String ans = "";
        for (int i = 0; i < k; i++) {
            ans += wor[i];
            if (i < k - 1) {
                ans += " ";
            }
        }
        return ans;
    }
}