/*class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i =0,j=0;
        HashSet<Character> hs = new HashSet<>();
        hs.add(s.charAt(i));
        int ans =1;
        while(j<s.length()-1){
            if(!hs.contains(s.charAt(j+1))){
                hs.add(s.charAt(j+1));
            }else{
                char c = s.charAt(j+1);
                while(hs.contains(c){
                    hs.remove(s.charAt(i));
                    i++;
                }
                hs.add(s.charAt(j+1));
            }
            ans = Math.max()
        }
    }
} */
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            HashSet<Character> seen = new HashSet<>();
            for (int j = i; j < n; j++) {
                char ch = s.charAt(j);
                if (seen.contains(ch)) {
                    break;
                }
                seen.add(ch);
                maxLen = Math.max(maxLen, j - i + 1);
            }
        }

        return maxLen;
    }
}