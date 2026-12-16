class Solution {
    public int compress(char[] chars) {
        String ans = "";
        int i = 0;
        int j = 1;
        while(i<chars.length){
            while(j<chars.length && chars[i] == chars[j]){
                j++;
            }
            int count = j-i;
            if(count>1){    
                ans+=Character.toString(chars[i])+count;
            }else{
                ans+=chars[i];
            }
            i=j;
            j=i+1;
        }
        for(int k=0;k<ans.length();k++){
            chars[k] = ans.charAt(k);
        }
        return ans.length();
    }
}