package twopointers;

import java.util.*;

public class Q6_ThreeSum {
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> triplet = new ArrayList<>();
//        Brute
//        for(int i = 0; i < nums.length; i++){
//            for(int j = i + 1; j < nums.length; j++){
//                for(int k = j + 1; k < nums.length; k++){
//                    if(nums[i] + nums[j] + nums[k] == 0){
//                        List<Integer> list = new ArrayList<>();
//                        list.add(nums[i]);
//                        list.add(nums[j]);
//                        list.add(nums[k]);
//                        Collections.sort(list);
//                        if(!triplet.contains(list)){
//                            triplet.add(list);
//                        }
//                    }
//                }
//            }
//        }
//        return triplet;

        // Better
//        for(int i = 0; i < nums.length; i++){
//            Set<Integer> set = new HashSet<>();
//            for(int j = i + 1; j < nums.length; j++){
//                List<Integer> list = new ArrayList<>();
//                int a = nums[i];
//                int b = nums[j];
//                int c = -(a+b);
//                if(set.contains(c)){
//                    list.add(a);
//                    list.add(b);
//                    list.add(c);
//                    Collections.sort(list);
//                    if(!triplet.contains(list)){
//                        triplet.add(list);
//                    }
//                }
//                set.add(nums[j]);
//            }
//        }
//        return triplet;
        
        //Optimal
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++){
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int j = i + 1;
            int k = nums.length - 1;
            while(j < k) {
                int a = nums[i];
                int b = nums[j];
                int c = nums[k];

                int sum = a + b + c;

                if (sum < 0) {
                    j++;

                } else if (sum > 0) {
                    k--;

                } else {
                    // Found a valid triplet
                    List<Integer> list = new ArrayList<>();
                    list.add(a);
                    list.add(b);
                    list.add(c);
                    triplet.add(list);
                    j++;
                    k--;
                    // Skip duplicate second elements
                    while (j < k && nums[j] == nums[j - 1]) {
                        j++;
                    }
                    // Skip duplicate third elements
                    while (j < k && nums[k] == nums[k + 1]) {
                        k--;
                    }
                }
            }
        }
        return triplet;
    }
    public static void main(String[] args) {
        int[] nums = {2, -2, 0, 3, -3, 5};
        int[] nums2 = {-1, 0, 1, 2, -1, -4};
        System.out.println(threeSum(nums2));
    }
}
