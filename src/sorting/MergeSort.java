package sorting;

public class MergeSort {

    public static void mergeSort(int[] arr, int start, int end){

        if(start >= end){
            return;
        }
        int mid = start + (end - start)/2;
        mergeSort(arr, start, mid);
        mergeSort(arr, mid + 1, end);
        merge(arr, start, mid, end);

    }

    public static void merge(int[] arr, int start, int mid, int end){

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
            arr[j] = temp[j - start];
        }
    }

    public static void main(String[] args) {

    }
}
