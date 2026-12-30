class Solution {
    public boolean isPerfectSquare(int num) {
        if(num == 1){
            return true;
        }
        for(long i=0; i*i<=num; i++){
            if(num == i*i){
                return true;
            }
        }

        return false;
    }
}