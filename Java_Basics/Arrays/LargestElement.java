package Arrays;
import java.util.Arrays;

class SecondLargestElement{

    public int bruteForce(int[] arr){
        int largeElement=arr[arr.length-1];
        int secondLargest=0;
        for(int i=arr.length-2;i>=0;i--){
            if(arr[i]!=largeElement){
                secondLargest=arr[i];
            }
        }
        return secondLargest;
    } 

    public int betterApproach(int[] arr){
        int largest=arr[0];
        int secondLargest=-1;

        for(int i=1;i<arr.length-1;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }

        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>secondLargest && arr[i]!=largest){
                secondLargest=arr[i];
            }
        }

        return secondLargest;
    }

    //Time complexity is O(N);
    public int optimalApproach(int[] arr){
        int largest=arr[0];
        int secondLargest=-1; // Asuming the array has no negative values. If it contains negative value then take Integer.MIN_VALUE
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>largest){
                secondLargest=largest;
                largest=arr[i];
            }
            else if(arr[i]<largest && arr[i]>secondLargest){
                secondLargest=arr[i];
            }
        }
        return secondLargest;
    }
}

public class LargestElement {

    //Time complexity is O(NlogN)
    int bruteForce(int[] arr){
        Arrays.sort(arr);
        int largeElement=arr[arr.length-1];
        return largeElement;
    }

    // Time complexity is O(N)
    int betterApproach(int[] arr){
        int largeElement=arr[0];
        for(int i=1;i<arr.length-1;i++){
            if(arr[i]>largeElement){
                largeElement=arr[i];
            }
        }
        return largeElement;
    }

    public static void main(String[] args) {
        int[] arr={3,2,1,5,2};
        LargestElement l1=new LargestElement();
        SecondLargestElement s1=new SecondLargestElement();
        int ans=s1.optimalApproach(arr);
        int result=l1.betterApproach(arr);
        System.out.println(result);
        System.out.println(ans);
    }
}


/*
 * The Maximum Length you can define in Array is 10^6 in Main Method. It si 10^7 if declared globally.
 */
