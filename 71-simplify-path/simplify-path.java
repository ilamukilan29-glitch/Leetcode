class Solution {
    public String simplifyPath(String path) {
        Stack<String> s = new Stack<>();
        String res[] = path.split("/");
        for(int i=0;i<res.length;i++){
            if(res[i].equals("..")){
                if(!s.isEmpty()){
                      s.pop();
                }
            }
            else if(res[i].equals(".") || res[i].equals("")){
                continue;
            }
            else{
                s.push(res[i]);
            }
        }
        String re = "";
        while(!s.isEmpty()){
            String t = "/"+s.pop();
            re=t+re;
        }
        return re.equals("")?"/":re;
    }
}