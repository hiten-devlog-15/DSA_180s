package twopointers;

import java.util.*;

public class Q8_4Sum {

    public static List<List<Integer>> fourSum(int[] nums, int target) {


        List<List<Integer>> result = new ArrayList<>();

        //Brute
//        for(int a = 0; a < nums.length; a++){
//            for (int b = a + 1; b < nums.length; b++){
//                for (int c = b + 1; c < nums.length; c++){
//                    for (int d = c + 1; d < nums.length; d++){
//                        List<Integer> quadruplet = new ArrayList<>();
//                        if(nums[a] + nums[b] + nums[c] + nums[d] == target){
//                            quadruplet.add(nums[a]);
//                            quadruplet.add(nums[b]);
//                            quadruplet.add(nums[c]);
//                            quadruplet.add(nums[d]);
//                            if(!result.contains(quadruplet)){
//                                result.add(quadruplet);
//                            }
//                        }
//                    }
//                }
//            }
//        }

//        Better
//        for (int a = 0; a < nums.length; a++){
//            for (int b = a + 1; b < nums.length; b++){
//                HashSet<Integer> set =new HashSet<>();
//                for (int c = b + 1; c < nums.length; c++){
//                    List<Integer> quadruplet = new ArrayList<>();
//                    int needed = target - (nums[a] + nums[b] + nums[c]);
//                    if(set.contains(needed)) {
//                        quadruplet.add(nums[a]);
//                        quadruplet.add(nums[b]);
//                        quadruplet.add(nums[c]);
//                        quadruplet.add(needed);
//                        Collections.sort(quadruplet);
//                        if (!result.contains(quadruplet)) {
//                            result.add(quadruplet);
//                        }
//                    }
//                    set.add(nums[c]);
//                }
//            }
//        }

        //Optimal
        Arrays.sort(nums);
        for(int a = 0; a < nums.length; a++){
            if (a > 0 && nums[a] == nums[a - 1]) {
                continue;
            }

            for(int b = a + 1; b < nums.length; b++){
                if (b > a + 1 && nums[b] == nums[b - 1]) {
                    continue;
                }
                int left = b+1;
                int right = nums.length-1;
                while(left < right){
                    long sum = (long) nums[a] + nums[b] + nums[left] + nums[right];
                    if(sum == target){
                        List<Integer> quad = new ArrayList<>();
                        quad.add(nums[a]);
                        quad.add(nums[b]);
                        quad.add(nums[left]);
                        quad.add(nums[right]);
                        result.add(quad);
                        left++;
                        right--;
                        while (left < right && nums[left] == nums[left - 1]) {
                            left++;
                        }

                        while (left < right && nums[right] == nums[right + 1]) {
                            right--;
                        }
                    }else if(sum < target){
                        left++;
                    }else if (sum > target){
                        right--;
                    }
                }
            }
        }

        return result;

    }

    public static void main(String[] args) {
//        int[] nums = {1, -2, 3, 5, 7, 9};
            int[] nums = {1, 0, -1, 0, -2, 2, 2};
        System.out.println(fourSum(nums, 0));

        int[] nums2 = {7, -7, 1, 2, 14, 3};
//        System.out.println(fourSum(nums2, 13));

        int[] nums3 = {2, 2, 2, 2, 2, 2};
        System.out.println(fourSum(nums3, 8));
    }
}
