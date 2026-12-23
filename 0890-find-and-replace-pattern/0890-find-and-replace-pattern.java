import java.util.*;

class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> ans = new ArrayList<>();
        int patternNum = 0;
        Map<Character, Integer> map = new HashMap<>();
        int num = 0;
        for (int i = 0; i < pattern.length(); i++) {
            patternNum *= 10;
            char c = pattern.charAt(i);
            if (!map.containsKey(c)) {
                map.put(c, num);
                num++;
            }
            patternNum += map.get(c);
        }
        for (String word : words) {
            int p = 0;
            int count = 0;
            Map<Character, Integer> map1 = new HashMap<>();
            for (int i = 0; i < word.length(); i++) {
                p *= 10;
                char c = word.charAt(i);
                if (!map1.containsKey(c)) {
                    map1.put(c, count);
                    count++;
                }
                p += map1.get(c);
            }
            if (p == patternNum) {
                ans.add(word);
            }
        }
        return ans;
    }
}