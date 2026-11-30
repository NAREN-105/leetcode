class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        for (int i = 0; i < heights.length - 1; i++) {
            for (int j = 0; j < names.length-1 -i; j++) {
                if (heights[j] > heights[j + 1]) {
                    int temp2 = heights[j];
                    heights[j] = heights[j + 1];
                    heights[j + 1] = temp2;
                    String temp1 = names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = temp1;
                }
            }
        }
        int k = 0;
        String arr[] = new String[heights.length];
        for (int i = heights.length - 1; i >= 0; i--) {
            arr[k++] = names[i];
        }
        return arr;
    }
}