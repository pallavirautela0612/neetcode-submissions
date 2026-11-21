class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> res = new ArrayList<>();
        dfs(n, 0, 0, res, new StringBuilder());
        
        return res;
    }

    private void dfs(int n, int openCount, int closeCount, List<String> res, StringBuilder sb) {

        // Base case: A valid combination has 'n' pairs, so total length is 2 * n.
        if (sb.length() == 2*n) {

            res.add(new String(sb.toString()));
            return;
        }

        // Pruning rule 1: We can add '(' as long as we haven't used all 'n' opening brackets.
        if (openCount < n) {

            sb.append("(");
            openCount++;

            dfs(n, openCount, closeCount, res, sb);

            sb.deleteCharAt(sb.length() -1);
            openCount--;
        }

        // Pruning rule 2: We can only add ')' if there are unmatched '(' brackets available
        if (closeCount < openCount) {

            sb.append(")");
            closeCount++;

            dfs(n, openCount, closeCount, res, sb);

            sb.deleteCharAt(sb.length() -1);
            closeCount--;
        }
    }
}
