package divideandconquer;

public class Q12_ReversePairs {

    public static int mergeSort(int[] array, int start, int end) {

        // Base case
        if (start >= end) {
            return 0;
        }
        int mid = start + (end - start) / 2;
            // Sort left half
        int leftCount = mergeSort(array, start, mid);
        // Sort right half
        int rightCount = mergeSort(array, mid + 1, end);

        int reversePairCount = count(array, start, mid, end);

        // Merge both sorted halves
        merge(array, start, mid, end);

        return leftCount + rightCount + reversePairCount;
    }

    public static int count(int[] arr, int start, int mid, int end){
        int count = 0;
        int right = mid + 1;
        for(int i = start; i <= mid; i++){
            while(right <= end && (long) arr[i] > 2L * arr[right]){
                right++;
            }
            count = count + (right - (mid + 1));
        }
        return count;
    }


    // Merges two sorted ranges into the original array.
    public static void merge(int[] array, int start, int mid, int end) {
        int left = start;
        int right = mid + 1;

        // Size of current subarray being merged
        int[] temp = new int[end - start + 1];

        int i = 0;

        // Compare elements from both halves
        while (left <= mid && right <= end) {
            if (array[left] <= array[right]) {
                temp[i] = array[left];
                left++;
            } else {
                temp[i] = array[right];
                right++;
            }
            i++;
        }

        // Copy remaining elements of left half
        while (left <= mid) {
            temp[i] = array[left];
            left++;
            i++;
        }

        // Copy remaining elements of right half
        while (right <= end) {
            temp[i] = array[right];
            right++;
            i++;
        }

        // Copy temp back to original array
        for (int j = start; j <= end; j++) {
            array[j] = temp[j - start];
        }
    }




    public static int reversePair(int[] nums){
//        int count = 0;
//        for(int i = 0; i < nums.length; i++){
//            for(int j = i+1; j < nums.length; j++){
//                long product = 2L * nums[j];
//                if(nums[i] > product){
//                    System.out.println(product);
//                    count++;
//                }
//            }
//        }
//        return count;
        return mergeSort(nums, 0, nums.length - 1);

    }
    public static void main(String[] args) {


        int[] nums = {2147483647,1073741824};
        System.out.println(reversePair(nums));
    }
}
