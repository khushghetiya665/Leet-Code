class Solution {
    public int[] sortedSquares(int[] nums) {
        int arr[] = new int[nums.length];
        int ptr1 = 0, ptr2 = nums.length - 1;
        int i = nums.length - 1;
        while (ptr1 <= ptr2) {
            if (Math.pow(nums[ptr1], 2) <= Math.pow(nums[ptr2], 2)) {
                arr[i] = (int) Math.pow(nums[ptr2], 2);
                ptr2--;
                i--;
            } else {
                arr[i] = (int) Math.pow(nums[ptr1], 2);
                ptr1++;
                i--;
            }
        }

        return arr;
    }
}