
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            hm.put(nums[i], i);
        }

        for (int[] arr : operations) {
            int oldVal = arr[0];
            int newVal = arr[1];

            int idx = hm.get(oldVal);

            nums[idx] = newVal;

            hm.remove(oldVal);
            hm.put(newVal, idx);
        }

        return nums;
    }
}
