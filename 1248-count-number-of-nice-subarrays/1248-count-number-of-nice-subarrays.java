class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return countAtMost(nums, k)
             - countAtMost(nums, k - 1);
    }
    private int countAtMost(int[] nums, int limit) {
 
        if (limit < 0) 
            return 0;
 
        int l = 0;
        int r = 0;
        int sum = 0;
        int count = 0;
 
        while(r < nums.length){
            sum = sum + (nums[r] % 2);
 
            while(sum > limit){
                sum = sum - (nums[l] % 2);
                l++;
            }
            count += r-l+1;
            r++;
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna