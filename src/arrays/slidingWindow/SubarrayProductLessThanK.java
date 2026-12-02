package arrays.slidingWindow;

// https://leetcode.com/problems/subarray-product-less-than-k/description/
public class SubarrayProductLessThanK {
    public int numSubarrayProductLessThanK(int[] nums, int k) {

        if(k<1){
            return 0;
        }

        int left =0;
        int product =1;
        int countSubarray =0;
        for (int right = 0; right < nums.length; right++) {
            product*=nums[right];

            while (product>=k){
                product/=nums[left];
                left++;
            }
            countSubarray+=right-left+1;
        }
        return countSubarray;
    }

    public static void main(String[] args) {
        SubarrayProductLessThanK solution = new SubarrayProductLessThanK();

        System.out.println(solution.numSubarrayProductLessThanK(new int[]{10, 5, 2, 6}, 100)); // Expected: 8
        System.out.println(solution.numSubarrayProductLessThanK(new int[]{1, 2, 3}, 0));         // Expected: 0
    }
}
