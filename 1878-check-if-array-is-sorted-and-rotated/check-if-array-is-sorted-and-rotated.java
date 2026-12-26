class Solution {
    public boolean check(int[] nums) {
        int n = nums.length;
        int i;
        for (i = 0; i < n - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                break;
            }
        }
        if (i == n) {
            return true;
        }
        int start = i + 1;

        for (int j = 1; j < n; j++) {
            if (nums[start % n] > nums[(start + 1) % n]) {
                return false;
            }
            start++;
        }

        return true;
    }
}