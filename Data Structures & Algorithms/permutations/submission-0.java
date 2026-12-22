class Solution {
    public List<List<Integer>> permute(int[] nums) {
        final List<List<Integer>> res = new ArrayList<>();
        final boolean[] usedElems = new boolean[nums.length];
        populatePermutations(res, new ArrayList<>(), usedElems, nums);
        return res;
    }

    private void populatePermutations(
        List<List<Integer>> res,
        List<Integer> permutation,
        boolean[] usedElems,
        int[] nums
    ) {
        if (permutation.size() == nums.length) {
            res.add(new ArrayList<>(permutation));
            return;
        }
        for (int i = 0; i < nums.length; ++i) {
            if (usedElems[i] == false) {
                usedElems[i] = true;
                permutation.add(nums[i]);
                populatePermutations(res, permutation, usedElems, nums);
                permutation.remove(permutation.size() - 1);
                usedElems[i] = false;
            }
        }
    }
}
 