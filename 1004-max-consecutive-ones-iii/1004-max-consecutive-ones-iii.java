class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0,r=0,zeros=0,max=0,len=0;
        while(r < nums.length){
            if(nums[r]==0) zeros++;
            while(zeros > k){
                if(nums[l]==0) zeros--;
                l++;
            }
            if(zeros <= k){
                len=r-l+1;
                max=Math.max(max,len);
            }
            r++;
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna