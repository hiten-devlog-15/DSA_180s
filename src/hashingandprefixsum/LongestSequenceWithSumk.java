package hashingandprefixsum;

public class LongestSequenceWithSumk {
    public static int longestSubarray(int[] nums, int k) {
        int maxLength = 0;
        for(int i = 0; i < nums.length; i++){
            int sum = 0;
            for(int j = i; j < nums.length; j++){
                sum += nums[j];
                if(sum == k){
                    int length = j - i + 1;
                    maxLength = Math.max(maxLength, length);
                }
            }
        }
        return maxLength;
    }

    public static void main(String[] args) {
        int[] nums = {10, 5, 2, 7, 1, 9};
        System.out.println(longestSubarray(nums, 15));

    }
}
