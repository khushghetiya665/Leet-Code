class Solution {
    public int minimumIndex(int[] capacity, int itemSize) {
        int min_index = -1;
        for (int i = 0; i < capacity.length; i++) {
            if (capacity[i] >= itemSize) {
                if (min_index == -1) {
                    min_index = i;
                }
                if (min_index != -1 && capacity[min_index] > capacity[i]) {
                    min_index = i;
                }
            }
        }
        return min_index;
    }
}