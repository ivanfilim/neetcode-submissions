class Solution {
    public int maxSubArray(int[] nums) {
        int res = nums[0];
        int curr = res;
        for (int i = 1; i < nums.length; ++i) {
            int newCurr;
            if (curr < 0) {
                newCurr = nums[i];
            } else {
                newCurr = curr + nums[i];    
            }
            if (newCurr < curr) {
                res = Math.max(res, curr);
                curr = 0;
            }
            curr = newCurr;
        }
        return Math.max(res, curr);
    }
}