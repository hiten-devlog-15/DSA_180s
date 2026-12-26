package hashingandprefixsum;

import java.util.HashMap;
import java.util.Map;

public class Q14_LongestSequenceWithSum_k {
    public static int longestSubarray(int[] nums, int k) {

        //Brute
//        int maxLength = 0;
//        for(int i = 0; i < nums.length; i++){
//            int sum = 0;
//            for(int j = i; j < nums.length; j++){
//                sum += nums[j];
//                if(sum == k){
//                    int length = j - i + 1;
//                    maxLength = Math.max(maxLength, length);
//                }
//            }
//        }
//        return maxLength;

        //Better
//        int maxLength = 0;
//        int prefixSum = 0;
//        Map<Integer, Integer> map = new HashMap<>();
//        for(int i = 0; i < nums.length; i++){
//            prefixSum += nums[i];
//            int required = prefixSum - k;
//            if(prefixSum == k){
//                maxLength = Math.max(maxLength, i+1);
//            }
//            if(map.containsKey(required)){
//                maxLength = Math.max(maxLength, i - map.get(required));
//            }
//            if (!map.containsKey(prefixSum)) {
//                map.put(prefixSum, i);
//            }
//        }
//        return maxLength;

        //Optimal
        if(nums.length == 0){
            return 0;
        }
        else{
            int left = 0;
            int right = 0;

            int sum = nums[0];
            int length = 0;

            while(right < nums.length){
                if (sum < k && right == nums.length - 1) {
                    break;
                }
                else if(sum < k){
                    right++;
                    sum += nums[right];
                } else if (sum == k){
                    length = Math.max(length, right - left + 1);
                    right++;
                    sum += nums[right];
                } else{
                    sum -= nums[left];
                    left++;
                }
            }
            return length;
        }

    }

    public static void main(String[] args) {
        int[] nums = {10, 5, 2, 7, 1, 9};
        int[] nums2 = {1, 2, 1, 1, 1, 3};
        int[] nums3 = {2, 0, 0, 0, 3};
        System.out.println(longestSubarray(nums3, 3));

    }
}
