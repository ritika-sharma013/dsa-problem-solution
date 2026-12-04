class Solution {
    public boolean checkPossibility(int[] nums) {
        int n = nums.length;
        int cnt = 0;

        for (int i = 0; i < n - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                cnt++;

                if (cnt > 1) { //not more than one modification 
                    return false;
                }

                    //Overwrite 
                    if(i == 0 || nums[i - 1] <= nums[i + 1]) {
                        nums[i] = nums[i + 1];
                    } else {
                        nums[i + 1] = nums[i];    
                    }
                

            }
        }
        return true;
    }
}