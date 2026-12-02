class Solution {
    public int minElement(int[] nums) {
        int minVal = Integer.MAX_VALUE; 
        for (int num : nums) {
            int digitSum = 0;
            while (num > 0) {
                digitSum += num % 10;
                num /= 10;
            }
            minVal = Math.min(minVal, digitSum);
        }
        return minVal;
    }
}
