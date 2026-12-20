class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int numOfSubsets = (int) Math.pow(2, nums.length);
        final List<List<Integer>> res = new ArrayList<>(numOfSubsets);
        for (int i = 0; i < numOfSubsets; ++i) {
            final List<Integer> subset = new ArrayList<>();
            int curr = i;
            int pow2 = 0;
            while (curr != 0) {
                if (curr % 2 != 0) {
                    subset.add(nums[pow2]);
                }
                curr /= 2;
                ++pow2;
            }
            res.add(subset);
        }
        return res;
    }
}
