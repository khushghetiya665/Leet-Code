class Solution {
    public int strStr(String haystack, String needle) {
        int ans = haystack.indexOf(needle);
        return ans;

        // for (int i = 0; i <= (haystack.length() - needle.length()); i++) {
        //     if (haystack.charAt(i) == needle.charAt(0)) {
        //         int k = i + 1, len = 1;
        //         for (int j = 1; j < needle.length(); j++) {
        //             if (haystack.charAt(k++) == needle.charAt(j)) {
        //                 len++;
        //             }
        //         }
        //         if (len == needle.length()) {
        //             return i;
        //         }
        //     }
        // }
        // return -1;
    }
}