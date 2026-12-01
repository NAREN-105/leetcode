class Solution {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];

        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        for (int i = 0; i < n; i++) {
            long rightSum = totalSum - leftSum - nums[i];

            long leftTotal = (long) nums[i] * i - leftSum;
            long rightTotal = rightSum - (long) nums[i] * (n - 1 - i);

            arr[i] = (int) (leftTotal + rightTotal);
            leftSum += nums[i];
        }

        return arr;
    }
}