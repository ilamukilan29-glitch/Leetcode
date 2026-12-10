class Solution {
    public int mySqrt(int n) {
    int i=0;
    for(i=1;i<=n/i;i++){
        
        if(i*i==n){
            return i;
        }
    }
    return i-1;
    }
    
        
}
