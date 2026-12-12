class Solution {
    public int countElements(int[] nums) {
        int n = nums.length;
        int count= 0;
        Arrays.sort(nums);
        int small = nums[0], greater = nums[n-1];
        for(int i = 0;i<n;i++){
            if(small == nums[i]) continue;
            else if (small < nums[i] && greater > nums[i]) count++;
            else if ( greater == nums[i] ) break;
        }
        return count;
    }
}