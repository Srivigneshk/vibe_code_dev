class Solution {
    public int maxScore(String s) {
        int n = s.length();
        int score = 0;
        int ones = 0;
        for(int i = 0; i < n; i++) {
            if(s.charAt(i) == '1') ones++;
        }
        int zeros = 0;
        int max = 0;
        for(int i = 0; i < n - 1; i++) {
            if(s.charAt(i) == '0') zeros++;
            else ones--;
            score = zeros + ones;
            max = Math.max(max, score);
        }
        return max;
    }
}