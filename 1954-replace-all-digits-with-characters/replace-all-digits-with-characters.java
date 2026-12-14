class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder(s);
        for(int i = 1; i < s.length(); i += 2) {
            int num = s.charAt(i) - '0';
            char ch = (char)(s.charAt(i - 1) + num);
            str.setCharAt(i, ch);
        }
        return str.toString();
    }
}