class Solution {
    public int singleNumber(int[] nums) {
        int value = 0;

        for(int i = 0; i < nums.length; i++) {
            value = value ^ nums[i]; //XOR of same element is 0 and not same element is 1 so if there is 1 then single element is found in array
        }
        return value;
    }
}