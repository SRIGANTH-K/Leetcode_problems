class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s== null || s.length()==0) return 0;
        int i=0, j=0;
        HashSet<Character> hs = new HashSet<>();
        hs.add(s.charAt(i));
        int ans = 1;
        while(j<s.length()-1){
            // check j+1
            if(!hs.contains(s.charAt(j+1))){
                hs.add(s.charAt(j+1));
                j++;
                ans = Math.max(ans, j-i+1);
            }else{
                char c = s.charAt(j+1);
                while(hs.contains(c)){
                    hs.remove(s.charAt(i));
                    i++;
                }
                hs.add(s.charAt(j+1));
                j++;
            }
        }
        return ans;
    }
}
