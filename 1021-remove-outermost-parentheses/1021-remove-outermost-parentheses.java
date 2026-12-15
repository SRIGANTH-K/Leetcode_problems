class Solution {
    public String removeOuterParentheses(String s) {
        String ans = "";
        Stack<Character> res = new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == '(' && res.size() == 0){
                res.push(s.charAt(i));
            }else if(s.charAt(i) == '('){
                res.push(s.charAt(i));
                ans += s.charAt(i);
            }
            else if(s.charAt(i) == ')' && res.size()>1){
                res.pop();
                ans += s.charAt(i);
            }else if(s.charAt(i) == ')' && res.size() == 1){
                res.pop();
            }
        }
        return ans;
    }
}