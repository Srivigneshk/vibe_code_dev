class Solution {
    public int maxFrequencyElements(int[] nums) {
        int max = 0, sum = 0;
        for(int i = 0; i < nums.length; i++) {
            boolean duplicate = false;
            for(int j = 0; j < i; j++) {
                if(nums[i] == nums[j]) {
                    duplicate = true;
                    break;
                }
            }
            if(duplicate) continue;
            int count = 0;
            for(int j = 0; j < nums.length; j++) {
                if(nums[i] == nums[j]) count++;
            }
            if(count > max) {
                max = count;
                sum = count;
            }
            else if(count == max) {
                sum += count;
            }
        }
        return sum;
    }
}