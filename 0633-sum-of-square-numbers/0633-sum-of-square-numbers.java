class Solution {
    public boolean judgeSquareSum(int c) {
        long l = 0;
        long h = (long)Math.sqrt(c);

        while(l <= h){
             
             if(l*l + h*h < c){
                l++;
             }else if (l*l + h*h > c ){
                h--;
             }else{
                return true;
             }

        }
    return false;
    }
}