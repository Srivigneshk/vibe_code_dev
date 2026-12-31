class Solution {
    public int findLucky(int[] arr) {
        int lucky = -1;
        for(int i = 0; i < arr.length; i++) {
            int count = 0;
            boolean duplicate = false;
            for(int j = 0; j < i; j++) {
                if(arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }
            }
            if(duplicate) continue;
            for(int j = 0; j < arr.length; j++) {
                if(arr[i] == arr[j]) count++;
            }
            if(arr[i] == count) lucky = Math.max(lucky, arr[i]);
        }
        return lucky;
    }
}