class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        int sum = 0;
        Arrays.sort(seats);
        Arrays.sort(students);
        for (int i = 0; i < students.length; i++) {
            if (students[i] == seats[i]) {
                continue;
            } else {
                sum += Math.abs(students[i] - seats[i]);
            }
        }
        return sum;
    }
}