class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        StringBuilder stack = new StringBuilder();
        backtrack(0, 0, n, stack, res);
        return res;
    }

    private void backtrack(int openN, int closedN, int n, StringBuilder stack, List<String> res) {
    
        if (openN == n && closedN == n) {
            res.add(stack.toString());
            return;
        }

        //add ( if open < n
        if (openN < n) {
            stack.append('(');
            backtrack(openN + 1, closedN, n, stack, res);
            stack.deleteCharAt(stack.length() - 1);
        }

        // add ) if close < open
        if (closedN < openN) {
            stack.append(')');
            backtrack(openN, closedN + 1, n, stack, res);
            stack.deleteCharAt(stack.length() - 1); 
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna