class Solution {
    public List<String> letterCombinations(String digits) {
        final List<String> res = new ArrayList<>();
        final Map<Integer, Set<Character>> charsMap = Map.of(
            2, Set.of('a', 'b', 'c'),
            3, Set.of('d', 'e', 'f'),
            4, Set.of('g', 'h', 'i'),
            5, Set.of('j', 'k', 'l'),
            6, Set.of('m', 'n', 'o'),
            7, Set.of('p', 'q', 'r', 's'),
            8, Set.of('t', 'u', 'v'),
            9, Set.of('w', 'x', 'y', 'z')
        );

        dfs(digits, charsMap, res, new StringBuilder(), 0);
        return res;
    }

    private void dfs(
            String digits, 
            Map<Integer, Set<Character>> charsMap,
            List<String> res,
            StringBuilder sb,
            int idx) {
        if (idx == digits.length()) {
            if (sb.length() > 0) {
                res.add(sb.toString());
            }
            return;
        }

        int digit = digits.charAt(idx) - '0';
        charsMap.get(digit).forEach(c -> {
            sb.append(c);
            dfs(digits, charsMap, res, sb, idx + 1);
            sb.deleteCharAt(sb.length() - 1);
        });

    }
}
