class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int ans=0;
        for(int i=0; i<nums.length; i++){
            int cnt=0;
            for(int j=i; j<nums.length; j++){
                if(nums[j] % 2 !=0){
                    cnt++;
                }
                if(cnt == k){
                    ans++;
                }
            }
        } 
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna