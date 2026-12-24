package hashingandprefixsum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Q13_2Sum {

    public static int[] twoSum(int[] nums, int target) {

        //Brute
        // for (int i = 0; i < nums.length; i++) {
        //     for(int j = i+1; j < nums.length; j++){
        //         if(nums[i] + nums[j] == target){
        //             return new int [] {i,j};
        //         }
        //     }
        // }
        // return new int[] {-1,-1};

        //Better
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int required = target - nums[i];
            if(map.containsKey(required)){
                return new int[] {i, map.get(required)};
            }
            if(!map.containsKey(nums[i])){
                map.put(nums[i], i);
            }
        }
        return new int[] {-1, -1};

    }


    public static void main(String[] args) {
        int[] nums = {2,7,11,15};
        System.out.println(Arrays.toString(twoSum(nums, 9)));
    }
}
