class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        final List<List<Integer>> res = new ArrayList<>();
        final List<Integer> subset = new ArrayList<>();
        dfs(res, subset, 0, nums);
        return res;
    }

    private void dfs(
        List<List<Integer>> res,
        List<Integer> subset,
        int idx,
        int[] nums) {
        if (idx == nums.length) {
            res.add(new ArrayList<>(subset));
            return;
        }
        subset.add(nums[idx]);
        dfs(res, subset, idx + 1, nums);
        subset.remove(Integer.valueOf(nums[idx]));
        dfs(res, subset, idx + 1, nums);
    }
}
