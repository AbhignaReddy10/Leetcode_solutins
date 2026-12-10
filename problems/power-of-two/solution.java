class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n<=0){
            return false;
        }
    else{
        for(int i=0; i<31;i++){
            int ans=(int) Math.pow(2,i);
            if(ans ==n){
            return true;
            }
       
     }
     return false;
    }
    }
}