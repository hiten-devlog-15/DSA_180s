package divideandconquer;

public class Q11_CountInversions {

    public static long mergeSortCountInversion(int[] arr, int start, int end){

        // public long numberOfInversions(int[] nums) {
        //     //Brute: Nested Loops
        //     long count = 0;
        //     for (int i = 0; i < nums.length; i++){
        //         for (int j = i+1; j < nums.length; j++){
        //             if(nums[i] > nums[j]){
        //                 count++;
        //             }
        //         }
        //     }
        //     return count;

        // }

        if(start >= end){
            return 0;
        }
        int mid = start + (end - start)/2;
        long leftCount = mergeSortCountInversion(arr, start, mid);
        long rightCount = mergeSortCountInversion(arr, mid + 1, end);
        long mergeCount = merge(arr, start, mid, end);
        return leftCount + rightCount + mergeCount;

    }

    public static long merge(int[] arr, int start, int mid, int end){
        long count = 0;
        int left = start;
        int right = mid + 1;
        int[] temp = new int[end - start +1];
        int i = 0;
        while(left <= mid && right <= end){
            if(arr[left] <= arr[right]){
                temp[i] = arr[left];
                left++;
            } else{
                temp[i] = arr[right];
                count = count + (mid - left + 1);
                right++;
            }
            i++;
        }
        while(left <= mid){
            temp[i] = arr[left];
            left++;
            i++;
        }
        while(right <= end){
            temp[i] = arr[right];
            right++;
            i++;
        }
        for (int j = 0; j < temp.length; j++) {
            arr[start + j] = temp[j];
        }
        return count;
    }


    public static long numberOfInversions(int[] nums) {
        return mergeSortCountInversion(nums,0, nums.length - 1);
    }
    public static void main(String[] args) {
        int[] nums = {2, 3, 7, 1, 3, 5};

//        System.out.println(numberOfInversions(nums));

        System.out.println(numberOfInversions(nums));
    }
}
