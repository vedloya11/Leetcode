class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (nums[i] % 2 == 0) {
                even.add(nums[i]);
            } else {
                odd.add(nums[i]);
            }
        }
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                nums[i] = even.remove(even.size() - 1);
            } else {
                nums[i] = odd.remove(odd.size() - 1);
            }
        }
        return nums;
    }
}
