class Solution {
    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        int x = coordinate1.charAt(0) + coordinate1.charAt(1);
        int y = coordinate2.charAt(0) + coordinate2.charAt(1);
        return x % 2 == y % 2;
    }
}