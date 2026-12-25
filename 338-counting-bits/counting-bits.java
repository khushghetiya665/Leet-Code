class Solution {
    public int[] countBits(int n) {
        int arr[] = new int[n + 1];

        for (int i = 0; i <= n; i++) {
            int count = 0;
            int temp = i;

            while (temp > 0) {
                int rem = temp % 2;
                temp = temp / 2;

                if (rem == 1) {
                    count++;
                }
            }
            arr[i] = count;
        }
        return arr;
    }
}