class Solution {
    public String reorganizeString(String s) {
        int[] freq = new int[26];
        int maxfreq = 0;
        int maxchar = 0;
        for(int i=0; i<s.length();i++){
            char c = s.charAt(i);
            freq[c-'a']++;
            if(freq[c-'a']>maxfreq){
                maxfreq = freq[c-'a'];
                maxchar = c-'a';
            }
        }
        if(maxfreq>(s.length()+1)/2){
            return "";
        }
        int idx = 0;
        char[] result = new char[s.length()];
        while(freq[maxchar]>0){
            result[idx] = (char) (maxchar+'a');
            idx+=2;
            freq[maxchar]--;
        }
        for(int j=0;j<26;j++){
            while(freq[j]>0){
                if(idx>=s.length()){
                    idx = 1;
                }
                result[idx] = (char) (j+'a');
                idx+=2;
                freq[j]--;
            }
        }
        return new String(result);
    }
}