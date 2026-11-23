package twopointers;

import java.util.Arrays;

public class Q7_NextPermutation {

    public static int[] nextPermutation(int[] nums) {
        // Your code goes here

        // Optimal
        int pivot = -1;
        int successor = -1;

        int left = 0;
        int right = nums.length - 1;
        for(int i = nums.length - 2; i >= 0; i--){
            if(nums[i] < nums[i+1]) {
                pivot = i;
                left = i+1;
                for(int j = nums.length - 1; j > i; j--) {
                    if (nums[j] > nums[pivot]) {
                        successor = j;
                        int temp = nums[pivot];
                        nums[pivot] = nums[successor];
                        nums[successor] = temp;
                        while(left < right){
                            int temp2 = nums[left];
                            nums[left] = nums[right];
                            nums[right] = temp2;
                            left++;
                            right--;
                        }
                        break;
                    }
                }
                break;
            }
        }

        int a = 0;
        int b = nums.length-1;
        if(pivot == -1){
            while(a < b){
                int temp = nums[a];
                nums[a] = nums[b];
                nums[b] = temp;
                a++;
                b--;
            }
        }
        return nums;
    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        int[] nums2 = {3, 2, 1};
        System.out.println(Arrays.toString(nextPermutation(nums )));
    }
}
