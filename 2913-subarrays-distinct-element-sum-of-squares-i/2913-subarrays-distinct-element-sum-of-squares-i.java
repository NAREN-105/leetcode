class Solution {
    public int sumCounts(List<Integer> nums) {
        ArrayList<Integer> as = new ArrayList<>();
        for (int i = 0; i < nums.size(); i++) {
            for (int j = 0; j < nums.size(); j++) {
                ArrayList<Integer> as1 = new ArrayList<>();
                for (int k = i; k <= j; k++) {
                    as1.add(nums.get(k));
                }
                Set<Integer>m=new HashSet<>();
                for (int a : as1) {
                    m.add(a);
                }
            as.add(m.size());
            }
        }
        int sum = 0;
        for (int i : as) {
            sum += i * i;
        }
        return sum;
    }
}