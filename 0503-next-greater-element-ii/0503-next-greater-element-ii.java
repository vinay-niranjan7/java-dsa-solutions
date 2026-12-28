class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n];
        ArrayDeque<Integer> stk = new ArrayDeque<>();
        for(int i=2*n-1; i>=0; i--){
            while(!stk.isEmpty() && stk.peek()<=nums[i%n])
                stk.pop();
            if(i < n){
                ans[i] = stk.isEmpty() ? -1 : stk.peek();
            }
            stk.push(nums[i%n]);
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna