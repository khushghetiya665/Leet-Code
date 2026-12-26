class Solution {
    public int maxAscendingSum(int[] nums) {
        int c_s = nums[0], m_s = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i - 1] < nums[i]) {
                c_s += nums[i];
                if (m_s < c_s) {
                    m_s = c_s;
                }
            } else {
                c_s = 0;
                c_s = nums[i];
            }
        }
        return m_s;
    }
}