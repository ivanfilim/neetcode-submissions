class Solution {
    public List<List<String>> partition(String s) {
        final List<List<String>> res = new ArrayList<>();
        final List<String> partition = new ArrayList<>();
        dfs(s, res, partition, 0);
        return res;
    }

    private void dfs(
            String s,
            List<List<String>> res,
            List<String> partition,
            int idx) {
        if (idx >= s.length()) {
            res.add(new ArrayList<>(partition));
            return;
        }
        for (int i = idx; i < s.length(); ++i) {
            String curr = s.substring(idx, i + 1);
            if (isPalindrome(curr)) {
                partition.add(curr);
                dfs(s, res, partition, i + 1);
                partition.remove(partition.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String str) {
        int l = 0, r = str.length() - 1;
        while (l <= r) {
            if (str.charAt(l) != str.charAt(r)) {
                return false;
            }
            ++l;
            --r;
        }
        return true;
    }
}
