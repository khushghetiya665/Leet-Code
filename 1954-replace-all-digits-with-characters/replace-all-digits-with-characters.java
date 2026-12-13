class Solution {
    public String replaceDigits(String s) {
        char str[] = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
                str[i] = s.charAt(i);
            } else {
                str[i] = (char) (s.charAt(i - 1) + s.charAt(i) - '0');
            }
        }

        return new String(str);
    }
}