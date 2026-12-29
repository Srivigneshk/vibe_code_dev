
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] d = new int[n];
        for(int i = 0; i < n; i++) {
            int v = lights[i];
            if(v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                d[left]++;
                if(right + 1 < n) {
                    d[right + 1]--;
                }
            }
        }
        int sum = 0;
        int count = 0;
        int ans = 0;
        for(int i = 0; i < n; i++) {
            sum += d[i];
            if(sum == 0) count++;
            else {
                ans += (count + 2) / 3;
                count = 0;
            }
        }
        ans += (count + 2) / 3;
        return ans;
    }
}