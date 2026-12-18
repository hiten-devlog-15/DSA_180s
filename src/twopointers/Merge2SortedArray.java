package twopointers;

import java.util.Arrays;

public class Merge2SortedArray {
    public static int[] merge(int[] nums1, int m, int[] nums2, int n) {

        //BRUTE - O(nlogn)
//        int[] temp = new int[m + n];
//        for (int i = 0; i < m; i++) {
//            temp[i] = nums1[i];
//        }
//        for (int j = 0; j < n; j++) {
//            temp[m + j] = nums2[j];
//        }
//        Arrays.sort(temp);


        //BRUTE - O(n)
//        int[] merged = new int[m+n];
//
//        int i = 0;
//        int j = 0;
//        int k = 0;
//        while(i < m && j < n){
//            if(nums1[i] < nums2[j]){
//                merged[k] = nums1[i];
//                i++;
//                k++;
//            }
//
//            else if(nums1[i] > nums2[j]){
//                merged[k] = nums2[j];
//                j++;
//                k++;
//            }
//
//            else {
//                merged[k] = nums1[i];
//                i++;
//                k++;
//                merged[k] = nums2[j];
//                j++;
//                k++;
//            }
//        }
//
//        while(j < n){
//            merged[k] = nums2[j];
//            j++;
//            k++;
//        }
//        while(i < m){
//            merged[k] = nums1[i];
//            i++;
//            k++;
//        }
//
//        for(int x = 0; x < nums1.length; x++){
//            nums1[x] = merged[x];
//        }
//        return nums1;

        // Optimal
        int i = m-1;
        int j = n-1;
        int k = nums1.length - 1;

        while(i >= 0 && j >= 0){
            if(nums1[i] > nums2[j]){
                nums1[k] = nums1[i];
                i--;
                k--;
            }
            else if (nums2[j] > nums1[i]){
                nums1[k] = nums2[j];
                j--;
                k--;
            }
            else{
                nums1[k] = nums1[i];
                i--;
                k--;

                nums1[k] = nums2[j];
                j--;
                k--;
            }
        }


        while(j > -1){
            nums1[k] = nums2[j];
            j--;
            k--;
        }

        return nums1;

    }

    public static void main(String[] args) {
//        int[] nums1 = {-5, -2, 4, 5, 0, 0, 0};
//        int[] nums2 = {-3, 1, 8};
        int[] nums1 = {-5, -2, 4, 5, 0, 0, 0};
        int[] nums2 = {-3, 1, 8};

        int m = 4;
        int n = 3;
//        int[] nums1 = {0, 2, 7, 8, 0, 0, 0};
//        int[] nums2 = {-7, -3, -1};
        System.out.println(Arrays.toString(merge(nums1, m, nums2, n)));
    }
}
