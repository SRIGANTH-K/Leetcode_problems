class Solution {
    public int partitionString(String s) {
        int[] freq = new int[26];
        int count = 0;
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(freq[c-'a']==0){
                freq[c-'a']++;
            }else if(freq[c-'a']==1){
                count++;
                Arrays.fill(freq,0);
                i=i-1;
            }else{
                count++;
            }
        }
        return count+1;
    }
}