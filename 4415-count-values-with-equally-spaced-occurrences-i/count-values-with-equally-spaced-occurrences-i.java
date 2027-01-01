class Solution {
    public int countSpecialIntegers(int[] nums) {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.putIfAbsent(nums[i], new ArrayList<>());
            map.get(nums[i]).add(i);
        }
        int count = 0;
        for (ArrayList<Integer> list : map.values()) {
            if (list.size() == 3) {
                int first = list.get(0);
                int second = list.get(1);
                int third = list.get(2);
                if (second - first == third - second) count++;
            }
        }
        return count;
    }
}