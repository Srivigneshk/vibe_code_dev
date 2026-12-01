class Solution {
    public String reorderSpaces(String text) {
        int spaces = 0;
        for(char ch : text.toCharArray()) {
            if(ch == ' ') spaces++;
        }
        String[] arr = text.trim().split("\\s+");
        int n = arr.length;
        int between = n == 1 ? 0 : spaces / (n - 1);
        int extra = n == 1 ? spaces : spaces % (n - 1);
        StringBuilder str = new StringBuilder();
        for(int i = 0; i < n; i++) {
            str.append(arr[i]);
            if(i < n - 1) {
                for(int j = 0; j < between; j++) str.append(" ");
            }
        }
        for(int i = 0; i < extra; i++) str.append(" ");
        return str.toString();
    }
}