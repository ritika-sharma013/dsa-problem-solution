class Solution {
    public long subArrayRanges(int[] nums) {
       
        int n = nums.length;
        long mxsum =0,mnsum = 0;

        for(int i = 0; i<n; i++){
            long currmin = nums[i];
            long currmax = nums[i];
            for(int j = i; j<n; j++){
                currmax = Math.max(currmax, nums[j]);
                currmin = Math.min(currmin , nums[j]);

                mxsum += currmax;
                mnsum += currmin;
            }
        }
        return mxsum - mnsum;
    }
}

// dry run 
// i = 0 -> min = 1, max = 1 
// j = 0 -> min = 1,1 = 1 
// max -> 1,1 = 1 
// maxsum = 1, minsum = 1

// j = 1 -> min = 1,2 = 1 
// max = 1,2 = 2 
// min = 1+1 = 2 
// max = 1+2 = 3 
