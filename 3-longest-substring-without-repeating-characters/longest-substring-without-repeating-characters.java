class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max=0;
        for(int j=0;j<s.length();j++){
                    String res="";
             for(int i=j;i<s.length();i++){
            char ch = s.charAt(i);
            if(res.indexOf(ch)==-1){
                res+=ch;
            }
            else{
               break;
            }
        }
            max=(max>res.length())?max:res.length();
        }
        return max;
    }
}