class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        int count = 0;
        for (int i = 0; i < words.length; i++) {
            String che = words[i];
            for (int j = i + 1; j < words.length; j++) {
                String wor = words[j];
                if (che.charAt(0) == wor.charAt(1) && che.charAt(1) == wor.charAt(0)) {
                    count++;
                }
            }
        }
        return count;
    }
}