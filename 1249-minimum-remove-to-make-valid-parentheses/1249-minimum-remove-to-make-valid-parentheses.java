class Solution {
    public String minRemoveToMakeValid(String s) {
        Stack<Character> st = new Stack<>();
        String ans ="";
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            
            if(c!=')' && c!='(') ans+=c;
            else if(c=='('){
                st.push(c);
                ans+=c;
            }else if(c==')' && !st.isEmpty()){
                st.pop();
                ans+=c;
            }
        }
        StringBuilder result = new StringBuilder();
        int toRemove = st.size();
        for(int j=ans.length()-1;j>=0;j--){
            char ch = ans.charAt(j);
            if(ch =='(' && toRemove>0){
                toRemove--;
                continue;
            }else{
                result.append(ch);
            }
        }
        return result.reverse().toString();
    }
}