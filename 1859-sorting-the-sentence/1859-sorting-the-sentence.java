class Solution {
    public String sortSentence(String s) {
        String spli[] = s.split(" ");
        ArrayList<Integer> as = new ArrayList<>();
        String str = "";
        for (int i = 0; i < spli.length; i++) {
            String in = spli[i];
            for (char ch : in.toCharArray()) {
                if (Character.isDigit(ch)) {
                    as.add(ch - '0');
                } else if (Character.isLetter(ch)) {
                    str += String.valueOf(ch);
                }
            }
            if (i < spli.length) {
                str += " ";
            }
        }
        String make[] = str.split(" ");
        String ans[] = new String[as.size()];
        for (int i = 0; i < as.size(); i++) {
            ans[as.get(i) - 1] = make[i];
        }
        String an = "";
        for (int i = 0; i < ans.length; i++) {
            an += ans[i];
            if (i < ans.length-1) {
                an += " ";
            }
        }
        return an;
    }
}