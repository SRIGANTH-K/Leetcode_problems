class Solution {
    public boolean pal(String s, int st, int end){
        int y = st;
        int z = end;
        while(y<=z){
            if(s.charAt(y) != s.charAt(z)){
                return false;
            }
            y++;
            z--;
        }
        return true;
    }

    public String longestPalindrome(String s) {
        int maxcount = 0;
        int start = 0;
        int end = 0;
        int i = 0;
        int j = s.length()-1;
        while(i<s.length()){
            if(j<i){
                i++;
                j=s.length()-1;
                continue;
            }
            
            if(s.charAt(i)==s.charAt(j)){
                int count = j-i+1;
                if(count>maxcount && pal(s,i,j)){
                    maxcount= count;
                    start = i;
                    end = j;
                }
            }
            j--;
        }      
        return s.substring(start,end+1);
    }
}