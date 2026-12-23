class Solution {
    public int earliestTime(int[][] tasks) {
        int earliest = Integer.MAX_VALUE;
        for(int i = 0; i < tasks.length; i++) {
            int value = tasks[i][0] + tasks[i][1];
            if(value < earliest) earliest = value;
        }
        return earliest;
    }
}