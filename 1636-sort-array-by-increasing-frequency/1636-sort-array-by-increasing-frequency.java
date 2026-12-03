class Solution {
    public int[] frequencySort(int[] nums) {
        Map<Integer, Integer> m = new HashMap<>();
        int arr[] = new int[nums.length];
        for (int i : nums) {
            m.put(i, m.getOrDefault(i, 0) + 1);
        }
        List<List<Integer>>as=new ArrayList<>();
        for (int i : m.keySet()) {
            as.add(Arrays.asList(i,m.get(i)));
        }
        as.sort((a, b) -> {
    if (!a.get(1).equals(b.get(1))) {
        return Integer.compare(a.get(1), b.get(1));

    }
    return Integer.compare(b.get(0), a.get(0));
});
        int ans[]=new int[nums.length];
        int k=0;
        for(List<Integer>as1:as){
            for(int i=0;i<as1.get(1);i++){
                ans[k++]=as1.get(0);
            }
        }
        return ans;
    }
}