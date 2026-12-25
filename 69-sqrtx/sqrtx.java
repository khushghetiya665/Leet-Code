
class Solution {
    public int mySqrt(int x) {
        if (x < 2) {
            return x;
        }

        long sq = 0;
        int temp = 1;

        for (int i = 1; i <= x; i++) {
            sq = (long) i * i;

            if (sq == x) {
                temp = i;
                break;
            }

            if (sq > x) {
                temp = i - 1;
                break;
            }
        }

        return temp;
    }
}
