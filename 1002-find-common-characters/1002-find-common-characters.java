class Solution {
    public List<String> commonChars(String[] words) {
        int[] minfreq = new int[26];
        Arrays.fill(minfreq, Integer.MAX_VALUE);
        for(int i=0;i<words.length;i++){
            int[] curr = new int[26];
            String str = words[i];
            for(int j=0;j<str.length();j++){
                char c = str.charAt(j);
                int val = c-'a';
                curr[val]++;
            }
            for(int k=0;k<26;k++){
                if(minfreq[k]>curr[k]){
                    minfreq[k] = curr[k];
                }
            }
        }
        List<String> ans = new ArrayList<>();
        for(int l=0;l<26;l++){
            while(minfreq[l]>0){
                if(minfreq[l]>0){
                    ans.add(String.valueOf((char) (l+'a')));
                    minfreq[l]--;
                }
            }
        }
        return ans;
    }
}   