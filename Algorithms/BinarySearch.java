package Algorithms;
public class BinarySearch {

    //cieling is a smallest element in an array which is greater or equals to target number.
    public static int ceilingNum(int[] arr, int  target){
        int start=0;
        int end=arr.length-1;

        // But what if the target is greater than the greatest number in an array
        if(target>arr[arr.length-1]){
            return -1;
        }

        while(start<=end){
            int mid=start+(end-start)/2;

            if(target<arr[mid]){
                end=mid-1;
            }
            else if (target>arr[mid]){
                start=mid+1;
            }
            else{
                return mid;
            }
        }
        return arr[start];
    }

    //floor is a greatest element in an array which is less than   or equals to target number.
    public static int FloorNum(int[] arr, int  target){
        int start=0;
        int end=arr.length-1;

        // But what if the target is greater than the greatest number in an array
        if(target>arr[arr.length-1]){
            return -1;
        }

        while(start<=end){
            int mid=start+(end-start)/2;

            if(target<arr[mid]){
                end=mid-1;
            }
            else if (target>arr[mid]){
                start=mid+1;
            }
            else{
                return mid;
            }
        }
        return arr[end];
    }

    public static int smallestLetter(char[] arr, char target){
        int start=0, end=arr.length-1;

        while(start<=end){
            int mid=start+(end-start)/2;

            if(target<arr[mid]){
                end=mid-1;
            }

            else if(target>arr[mid]){
                start=mid+1;
            }
        }
        return arr[start]%arr.length;
    }

    public static int binarySearch(int[] arr, int target){
        int start=0;
        int end=arr.length-1;

        //Finding wheather the array is sorted in ascending or descending
        boolean isAsc=arr[start]<arr[end];

        while(start<=end){
            int mid=start+(end-start)/2;

            if(target==arr[mid]){
                return mid;
            }

            if(isAsc){
                if(target>arr[mid]){
                    start=mid+1;
                }
                else{
                    end=mid-1;
                }
            }

            else{
                if(target>arr[mid]){
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
            
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr={-18,-12,-4,2,3,4,16,30,35,45,60};
        int target=18;
        int result=ceilingNum(arr,target);
        System.out.println(result);
    }
}


/*
 * Binary Search.
 * Why Binary Search ?
 * 1) Watch kunal Kushwaha binary search video from timestamp 20:00 to 30:00.
 * 2) Time Complexity is log N.
 * 3) If we gave any array containing of 1 million elements then linear seach makes 1 million comparisions to find the element 
 * but binary search takes only 20 comparisions to find the element.
 * As the Size increases the time remains constant for Best case scenario
 * Take the Middle element of an array.
 * Check the target element.
 * If (target > middle element) => search in the right side of middle element,
 * If (target < middle element) => search in the left side of middle element.
 * If (target element == middle element) => Then the answer is middle element.
 * If start Index becomes > end Index  Then element not found.
 */