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
            ++open;
            appendOpen(res, sb, open, closed, n);
            sb.deleteCharAt(sb.length() - 1);
            --open;
        }
        if (closed < open) {
            appendClosed(res, sb, open, closed, n);
        }
    }

    private void appendClosed(List<String> res, StringBuilder sb, int open, int closed, int n) {
        sb.append(")");
        ++closed;
        appendOpen(res, sb, open, closed, n);
        sb.deleteCharAt(sb.length() - 1);
        --closed;
    }
}
