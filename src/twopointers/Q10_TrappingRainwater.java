package twopointers;

public class Q10_TrappingRainwater {
    public static int trap(int[] height) {

        // Brute: PrefixMax + SuffixMax approach
//        if(height.length <= 2){
//            return 0;
//        }
//        else{
//            int amount = 0;
//
//            int[] prefixMax = new int[height.length];
//            prefixMax[0] = height[0];
//            for(int i = 1; i < height.length; i++){
//                prefixMax[i] = Math.max(prefixMax[i-1], height[i]);
//            }
//
//            int[] suffixMax = new int[height.length];
//            suffixMax[height.length-1] = height[height.length-1];
//            for(int i = height.length - 2; i >= 0; i--){
//                suffixMax[i] = Math.max(suffixMax[i+1], height[i]);
//            }
//
//            for(int i = 0; i < height.length; i++){
//                int minimum = Math.min(prefixMax[i], suffixMax[i]);
//                amount = amount + (minimum - height[i]);
//            }
//
//            return amount;

        //Optimal: 2 Pointer
        int amount = 0;

        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;

        while (left < right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);

            if(leftMax <= rightMax){
                amount = amount + leftMax - height[left];
                left++;
            }
            else{
                amount = amount + rightMax - height[right];
                right--;
            }
        }
        return amount;
    }



    public static void main(String[] args) {
        int[] height = {4, 2, 0, 3, 2, 5};
        System.out.println(trap(height));
    }
}
