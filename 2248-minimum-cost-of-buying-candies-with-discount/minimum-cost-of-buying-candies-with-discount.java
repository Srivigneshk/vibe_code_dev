class Solution {
    public int minimumCost(int[] cost) {
        Arrays.sort(cost);
        int sum = 0;
        int n = cost.length;
        for(int i = n-1; i >= 0;i--){
            if((n-1-i) % 3 == 2) continue;
            sum+=cost[i];
        }
        return sum;
    }
}