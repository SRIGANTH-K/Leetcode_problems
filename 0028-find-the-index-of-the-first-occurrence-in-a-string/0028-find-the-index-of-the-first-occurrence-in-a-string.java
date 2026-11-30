class Solution {
    public int strStr(String s, String t) {
        int i=0, j=0;
        while(i<s.length()){
            int k=i;
            while(k<s.length() && j<t.length() && s.charAt(k) == t.charAt(j)){
                k++;
                j++;
            }
            if (j==t.length()) return i;
            if (k == s.length()) return -1;
            i++;
            j=0;
        }
        return -1;
    }
}