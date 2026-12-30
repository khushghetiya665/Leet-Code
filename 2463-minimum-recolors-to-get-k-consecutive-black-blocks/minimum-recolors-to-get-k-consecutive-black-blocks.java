class Solution {
    public int minimumRecolors(String blocks, int k) {
        int w = 0, i;
        for (i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') {
                w++;
            }
        }
        int min = w;
        for (int j = i; j < blocks.length(); j++) {
            if (blocks.charAt(j - k) == 'W') {
                w--;
            }
            if (blocks.charAt(j) == 'W') {
                w++;
            }
            if (w >= 0 && min > w) {
                min = w;
            }
        }
        return min;
    }
}