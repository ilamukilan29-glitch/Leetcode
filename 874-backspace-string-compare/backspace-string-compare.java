class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> s1 = new Stack<>();
        Stack<Character> s2 = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='#'){
                if(!s1.isEmpty()){
                                    s1.pop();

                }
            }else{
                s1.push(ch);
            }
        }
        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);
            if(ch=='#'){
                if(!s2.isEmpty()){
                    s2.pop();
                }
                
            }else{
                s2.push(ch);
            }
        }
        while(!s1.isEmpty() && !s2.isEmpty()){
            char v=s1.pop();
            char v1=s2.pop();
            if(v!=v1){
                return false;
            }
        }
        if(!s1.isEmpty() || !s2.isEmpty()){
            return false;
        }
        return true;
    }
}