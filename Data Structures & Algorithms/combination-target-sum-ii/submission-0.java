class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        final List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        combinationSumRecursive(res, new ArrayList<>(), 0, 0, candidates, target);
        return res;
    }

    private void combinationSumRecursive(
            List<List<Integer>> res,
            List<Integer> currComb,
            int sum,
            int pos,
            int[] candidates,
            int target) {
        if (sum == target) {
            res.add(new ArrayList<>(currComb));
            return;
        } else if (sum > target || pos >= candidates.length) {
            return;
        }

        // add candidate on pos
        currComb.add(candidates[pos]);
        combinationSumRecursive(res, currComb, sum + candidates[pos], pos + 1, candidates, target);
        currComb.remove(currComb.size() - 1);

        // do not add cadidate on pos
        do {
            ++pos;
        }
        while (pos < candidates.length && candidates[pos] == candidates[pos - 1]);
        if (pos < candidates.length) {
            combinationSumRecursive(res, currComb, sum, pos, candidates, target);
        }
    }
}
