class Solution {
    public int arraySign(int[] nums) {
        int ans = 1;
        for (int i = 0; i < nums.length; i++) {
            ans = ans * signFunc(nums[i]);
        }

        return ans;
    }

    public static int signFunc(int x) {
        if (x >= 1) {
            return 1;
        } else if (x <= -1) {
            return -1;
        } else {
            return 0;
        }
    }
}