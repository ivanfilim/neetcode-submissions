class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        final List<List<Integer>> res = new ArrayList<>();
        res.add(Collections.emptyList());
        Arrays.sort(nums);
        subsets(res, new ArrayList<>(), 0, nums);
        return res;
    }

    private void subsets(
            List<List<Integer>> res,
            List<Integer> currSubset,
            int pos,
            int[] nums) {
        if (pos == nums.length) {
            return;
        }
        currSubset.add(nums[pos]);
        res.add(new ArrayList<>(currSubset));
        subsets(res, currSubset, pos + 1, nums);
        currSubset.remove(currSubset.size() - 1);
        do {
            ++pos;
        } while (pos < nums.length && nums[pos] == nums[pos - 1]);
        subsets(res, currSubset, pos, nums);
    }
}
