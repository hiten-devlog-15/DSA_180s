package hashingandprefixsum;

import java.util.Arrays;
import java.util.HashSet;

public class Q14_LongestConsecutiveSequenceLength {

    public static int longestConsecutive(int[] nums) {
        //Brute
//        if(nums.length == 0){
//            return 0;
//        }
//        else{
//            Arrays.sort(nums);
//            int maxLength = 1;
//            int length = 1;
//            for(int i = 0; i < nums.length - 1; i++){
//                if(nums[i+1] - nums[i] == 1){
//                    length++;
//                    maxLength = Math.max(maxLength, length);
//                }
//                else if (nums[i+1] - nums[i] == 0) {
//
//                }
//                else {
//                    length = 1;
//                }
//            }
//            return maxLength;
//        }

        //Optimal
        if(nums.length == 0){
            return 0;
        }else {
            int maxLength = 1;

            HashSet<Integer> set = new HashSet<>();
            for(int i : nums){
                set.add(i);
            }

            for(int num : set){
                int length = 1;
                if(!set.contains(num - 1)){
                    int startingPoint = num;
                    while(set.contains(startingPoint + 1)){
                        length++;
                        maxLength = Math.max(maxLength, length);
                        startingPoint += 1;
                    }
                }
            }
            return maxLength;
        }

    }

    public static void main(String[] args) {
//        int[] nums = {100, 4, 200, 1, 3, 2};
//        int[] nums = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        int[] nums = {7,-6,0,-11,-16,18,18,-18,4,5,5,-19};
        System.out.println(longestConsecutive(nums));
    }
}
