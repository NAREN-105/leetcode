class Solution {
    public int sumCounts(List<Integer> nums) {
        ArrayList<Integer> as = new ArrayList<>();
        for (int i = 0; i < nums.size(); i++) {
            for (int j = 0; j < nums.size(); j++) {
                ArrayList<Integer> as1 = new ArrayList<>();
                for (int k = i; k <= j; k++) {
                    as1.add(nums.get(k));
                }
                Map<Integer, Integer> m = new HashMap<>();
                for (int mk : as1) {
                    m.put(mk, m.getOrDefault(mk, 0) + 1);
                }
                int co = 0;
                for (int pk : m.keySet()) {
                    co++;
                }
            as.add(co);
            }
        }
        int sum = 0;
        for (int i : as) {
            sum += i * i;
        }
        return sum;
    }
}