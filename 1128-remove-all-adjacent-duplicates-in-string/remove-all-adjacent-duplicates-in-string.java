class Solution {
    public String removeDuplicates(String s) {
      Stack<Character> res = new Stack<>();
      for(int i=0;i<s.length();i++){
        char ch = s.charAt(i);
        if(!res.isEmpty() && res.peek()==ch){
            res.pop();
        }
        else{
            res.push(ch);
        }
      }
      String es="";
        while(!res.isEmpty()){
            char ch = res.peek();
            es=ch+es;
            res.pop();
        }
      
      return es;
    }
}