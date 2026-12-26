class Solution {
    public int[] diStringMatch(String s) {
        int arr[] = new int[s.length() + 1];

        int low = 0, high = arr.length - 1;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'I') {
                arr[i] = low++;
            } else {
                arr[i] = high--;
            }
        }

        arr[arr.length - 1] = low;

        return arr;
    }
}