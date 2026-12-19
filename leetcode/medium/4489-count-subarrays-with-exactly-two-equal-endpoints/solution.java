class Solution {
    public int countSubarrays(int[] nums) {
        HashSet<Integer> set =new HashSet<>();
        for(int x: nums)
            {
                set.add(x);
            }
        return nums.length-set.size();
    }
}