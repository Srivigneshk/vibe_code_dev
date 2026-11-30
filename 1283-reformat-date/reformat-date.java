class Solution {
    public String reformatDate(String date) {
        String[] arr = date.split(" ");
        String day = arr[0].substring(0, arr[0].length() - 2);
        String month = arr[1];
        String year = arr[2];
        String[] months = {
            "Jan", "Feb", "Mar", "Apr",
            "May", "Jun", "Jul", "Aug",
            "Sep", "Oct", "Nov", "Dec"
        };
        int m = 0;
        for(int i = 0; i < 12; i++) {
            if(months[i].equals(month)) {
                m = i + 1;
                break;
            }
        }
        return String.format("%s-%02d-%02d",
                             year, m, Integer.parseInt(day));
    }
}