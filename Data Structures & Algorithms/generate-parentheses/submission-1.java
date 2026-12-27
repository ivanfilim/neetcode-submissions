class Solution {
    public List<String> generateParenthesis(int n) {
        final List<String> res = new ArrayList<>();
        appendOpen(res, new StringBuilder(), 0, 0, n);
        return res;
    }

    private void appendOpen(List<String> res, StringBuilder sb, int open, int closed, int n) {
        if (open == closed && open == n) {
            res.add(sb.toString());
        }
        if (open < n) {
            sb.append("(");
            appendOpen(res, sb, open + 1, closed, n);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (closed < open) {
            appendClosed(res, sb, open, closed, n);
        }
    }

    private void appendClosed(List<String> res, StringBuilder sb, int open, int closed, int n) {
        sb.append(")");
        appendOpen(res, sb, open, closed + 1, n);
        sb.deleteCharAt(sb.length() - 1);
    }
}
