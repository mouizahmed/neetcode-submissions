// left pass into right pass method
// same time complexity, but space complexity is O(1) instead of O(n)
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int len = nums.length;
        int[] res = new int[len];

        // left pass
        res[0] = 1;
        for (int i = 1; i < len; i++) res[i] = res[i-1] * nums[i-1];

        // right pass
        int right = 1;
        for (int i = len-1; i >= 0; i--) {
            res[i] *= right;
            right *= nums[i];
        }

        return res;
    }
}  
