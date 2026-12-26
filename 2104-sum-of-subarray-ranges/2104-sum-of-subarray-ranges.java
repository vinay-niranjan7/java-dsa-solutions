class Solution {
    public long subArrayRanges(int[] nums) {
        long sum= 0l;
        for(int i=0; i<nums.length; i++){
            int min=Integer.MAX_VALUE;
            int max=Integer.MIN_VALUE;
            for(int j=i; j<nums.length; j++){
                if(nums[j]<min){
                    min=nums[j];
                }
                if(nums[j]>max){
                    max=nums[j];
                }
                sum+=max-min;
            }
        }
        return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna