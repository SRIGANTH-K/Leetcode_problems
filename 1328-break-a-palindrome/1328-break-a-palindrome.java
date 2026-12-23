class Solution {
    public String breakPalindrome(String s) {
        int n = s.length();
        if (n == 1) {
            return "";
        }
        
        char[] chars = s.toCharArray();
        for (int i = 0; i < n / 2; i++) {
            if (chars[i] != 'a') {
                chars[i] = 'a';
                return new String(chars);
            }
        }
        chars[n - 1] = 'b';
        return new String(chars);
    }
}