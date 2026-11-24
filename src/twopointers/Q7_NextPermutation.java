package twopointers;

import java.util.Arrays;

public class Q7_NextPermutation {

    public static int[] nextPermutation(int[] nums) {
        // Your code goes here

        // Optimal
        int pivot = -1;
        int left = 0;
        int right = nums.length - 1;
        for(int i = nums.length - 2; i >= 0; i--){
            if(nums[i] < nums[i + 1]) {
                pivot = i;

                for(int j = nums.length - 1; j > i; j--) {
                    if (nums[j] > nums[pivot]) {
                        int temp = nums[pivot];
                        nums[pivot] = nums[j];
                        nums[j] = temp;
                        break;
                    }
                }
                break;
            }
        }

        if(pivot == -1){
            left = 0;
        }else{
            left = pivot +1;
        }

        while(left < right){
            int temp2 = nums[left];
            nums[left] = nums[right];
            nums[right] = temp2;
            left++;
            right--;
        }

        return nums;
    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        int[] nums2 = {3, 2, 1};
        System.out.println(Arrays.toString(nextPermutation(nums )));
    }
}
