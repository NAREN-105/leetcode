class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int tot=0;
        for (String st : words) {
            int count = 0;
            for (char ch : st.toCharArray()) {
                if (allowed.contains(String.valueOf(ch))) {
                    count++;
                }
            }
            if (count == st.length()) {
                tot++;
            }
        }
        return tot;
    }
}