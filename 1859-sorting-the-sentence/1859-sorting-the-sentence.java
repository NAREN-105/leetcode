class Solution {
    public String sortSentence(String s) {
        String split[] = s.split(" ");
        String ans[] = new String[split.length];
        for (int i = 0; i < split.length; i++) {
            String word = split[i];
            int ind = word.charAt(word.length() - 1)-'1';
            ans[ind] = word.substring(0, word.length() - 1);
        }

        return String.join(" ", ans);
    }
}