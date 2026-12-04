class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for(int i =0; i<n; i++){
            if(s.charAt(i) == s.charAt(n-i-1)){
                return i;
            }
        }
        return -1;
    }
}

// s = "abcacbd"
// i = 0 -> a 
// n-i-1 = 7-0-1 = 6 -> d 
// a != d 
// i ++ , j--
// i = 1 -> b 
// n-i-1 = 7-1-1 = 5 = b 
// return i ;