class Solution {
    public int countKeyChanges(String s) {
        int count = 0;
        char ch[] = s.toCharArray();
        for (int i = 0; i < ch.length - 1; i++) {
            char c1 = Character.toLowerCase(ch[i]);
            char c2 = Character.toLowerCase(ch[i+1]);
            if (c1 != c2) {
                count++;
            }
        }
        return count;
    }
}