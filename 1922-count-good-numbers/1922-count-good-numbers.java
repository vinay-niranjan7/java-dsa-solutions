class Solution {
    private static final int MOD = 1_000_000_007;

    public int countGoodNumbers(long n) {
        long evenPosi = (n+1)/2;
        long oddPosi = n/2;

        long result = (mult(5, evenPosi) * mult(4, oddPosi)) % MOD;
        return (int) result;
    }

    private long mult(long x, long digits) {
        long res = 1;
        while (digits > 0) {
            if (digits % 2 == 1) {
                res = (res * x) % MOD;
            }
            x = (x * x) % MOD;
            digits /= 2;
        }
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna