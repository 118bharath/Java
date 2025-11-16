package Sorting_Algorithms;

import java.util.Arrays;

public class BubbleSort {
    
    public static int[] bubbleSort(int[] nums){
        boolean isSorted;

        for(int i=0; i<nums.length; i++){
            isSorted=false;
            for(int j=1;j<nums.length-i;j++){
                if(nums[j]<nums[j-1]){
                    int temp=nums[j];
                    nums[j]=nums[j-1];
                    nums[j-1]=temp;
                    isSorted=true;
                }
            }
            if(!isSorted){
                break;
            }
        }

        return nums;
    }

    public static void main(String[] args) {
        int[] nums={10,20,20,30,10};
        int[] result=bubbleSort(nums);
        System.out.println(Arrays.toString(result));
    }
}
