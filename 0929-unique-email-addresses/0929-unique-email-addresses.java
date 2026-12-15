class Solution {
    public int numUniqueEmails(String[] emails) {
        Set<String> res = new HashSet<>();
        for(int i=0;i<emails.length;i++){
            String lname = "";
            String dname = "";
            String ans = "";
            int atnum = 0;
            String newstr = emails[i];
            for(int j=0;j<newstr.length();j++){
                if(newstr.charAt(j) == '@'){
                    atnum = j;
                    break;
                }
            }
            lname = newstr.substring(0,atnum);
            dname = newstr.substring(atnum,newstr.length());
            String lname2 = "";
            for(int k=0;k<lname.length();k++){
                if(lname.charAt(k) != '.' && lname.charAt(k) != '+'){
                    lname2 += lname.charAt(k); 
                }else if(lname.charAt(k) == '.') continue;
                else if(lname.charAt(k) == '+') break;
            }
            ans = lname2 + dname;
            res.add(ans);
        }
        return res.size();
    }
}