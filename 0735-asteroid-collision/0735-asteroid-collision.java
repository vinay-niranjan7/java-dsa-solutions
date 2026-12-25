class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        ArrayDeque<Integer> stk = new ArrayDeque<>();

        for (int ele : asteroids) {
            boolean alive = true;

            while (alive && ele < 0 && !stk.isEmpty() && stk.peek() > 0) {
                
                if (stk.peek() < -ele) {
                    stk.pop();
                }
                else if (stk.peek() == -ele) {
                    stk.pop();
                    alive = false;
                }
                else {
                    alive = false;
                }
            }

            if (alive) {
                stk.push(ele);
            }
        }

        int[] ans = new int[stk.size()];
        for (int i = ans.length - 1; i >= 0; i--) {
            ans[i] = stk.pop();
        }
        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna