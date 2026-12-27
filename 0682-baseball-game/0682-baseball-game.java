class Solution {
    public int calPoints(String[] operations) {
        int sum=0;
        ArrayDeque<Integer> stk = new ArrayDeque<>();
        for(String op : operations){

            if(op.equals("C")){
                sum-=stk.pop();
            }
            else if(op.equals("D")){
                int score = stk.peek() * 2;
                stk.push(score);
                sum += score;
            }
            else if(op.equals("+")){
                int first = stk.pop();
                int second = stk.peek();
                int score = first + second;
                stk.push(first);
                stk.push(score);
                sum += score;
            }
            else{
                int score = Integer.parseInt(op);
                stk.push(score);
                sum += score;
            }
        }
        return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna