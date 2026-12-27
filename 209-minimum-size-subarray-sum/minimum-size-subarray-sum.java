class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int k1 = 0, k2 = 0, sum = 0, min = Integer.MAX_VALUE;
        while (k1 < nums.length) {
            if (sum >= target) {
                min = Math.min(min, k2 - k1);
                sum = sum - nums[k1++];
            } else if (k2 < nums.length) {
                sum += nums[k2++];
            } else {
                break;
            }
        }
        return min == Integer.MAX_VALUE ? 0 : min;
    }
}