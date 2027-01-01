class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();

        if (nums.length == 1) {
            ans.add(nums[0]);
            return ans;
        }

        int count1 = 0, count2 = 0;
        int candidate1 = 0, candidate2 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == candidate1) {
                count1++;
            } else if (nums[i] == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = nums[i];
                count1++;
            } else if (count2 == 0) {
                candidate2 = nums[i];
                count2++;
            } else {
                count1--;
                count2--;
            }
        }

        int freq1 = 0, freq2 = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == candidate1) {
                freq1++;
            } else if (nums[i] == candidate2) {
                freq2++;
            }
        }

        if (freq1 > nums.length / 3)
            ans.add(candidate1);
        if (freq2 > nums.length / 3)
            ans.add(candidate2);

        return ans;
    }
}