class Solution {
    public String capitalizeTitle(String title) {
        String[] arr = title.split(" ");
        for(int i = 0 ;i< arr.length;i++){
            arr[i] = arr[i].toLowerCase();
            if(arr[i].length() >= 3) {
                arr[i] = arr[i].substring(0, 1).toUpperCase() + arr[i].substring(1);
            }
        }
        return String.join(" ", arr);
    }
}