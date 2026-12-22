class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        final List<List<Integer>> res = new ArrayList<>();
        final List<Integer> initialCombination = new ArrayList<>();
        combinationSum(
            res,
            initialCombination,
            0,
            1,
            candidates,
            target
        );
        initialCombination.add(candidates[0]);
        combinationSum(
            res,
            initialCombination,
            candidates[0],
            0,
            candidates,
            target
        );
        return res;
    }

    private void combinationSum(
            List<List<Integer>> res,
            List<Integer> currComb,
            int currCombSum,
            int pos,
            int[] candidates,
            int target) {

        if (currCombSum == target) {
            res.add(new ArrayList<>(currComb));
            return;
        } else if (currCombSum > target) {
            return;
        }
        if (pos < candidates.length) {
            currComb.add(candidates[pos]);
            combinationSum(
                res,
                currComb,
                currCombSum + candidates[pos],
                pos,
                candidates,
                target
            );
            currComb.remove(currComb.size() - 1);
        }
        if (pos + 1 < candidates.length) {
            combinationSum(
                res,
                currComb,
                currCombSum,
                pos + 1,
                candidates,
                target
            );
        }
    }
}