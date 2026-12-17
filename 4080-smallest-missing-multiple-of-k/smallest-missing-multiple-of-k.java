class Solution {
    public int missingMultiple(int[] nums, int k) {
        int miss = k;
        while(true) {
            boolean found = false;
            for(int i = 0; i < nums.length; i++) {
                if(nums[i] == miss) {
                    found = true;
                    break;
                }
            }
            if(!found) {
                return miss;
            }
            miss += k;
        }
    }
}