class Solution {
    public int distributeCandies(int[] candyType) {
        int ans = candyType.length / 2;
        int count = 1;
        for (int i = 1; i <= candyType.length - 1; i++) {
            int temp = 0;
            for (int j = i - 1; j >= 0; j--) {
                if (candyType[i] == candyType[j]) {
                    temp = 1;
                    break;
                }
            }
            if (temp == 0) {
                count++;
            }
        }

        return Math.min(ans, count);
    }
}