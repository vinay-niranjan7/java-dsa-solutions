class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int maxFruits = 0;
        int L = 0;

        while (L < n) {
            int[] freq = new int[ fruits.length + 1 ];
            int types = 0;
            int R = L;

            while (R < n) {
                if (freq[fruits[R]] == 0) {
                    types++;
                }

                freq[fruits[R]]++;

                if (types > 2) {
                    break;
                }

                maxFruits = Math.max(maxFruits, R - L + 1);
                R++;
            }

            L++;
        }

        return maxFruits;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna