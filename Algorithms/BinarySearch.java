package Algorithms;

class TwoDBinarySearch{
    static int[] search(int[][] matrix, int target){
        int r=0;
        int c=matrix.length-1;

        while(r<matrix.length && c>=0){
            if(matrix[r][c]==target){
                return new int[]{r,c};
            }
            if(matrix[r][c]<target){
                r++;
            }
            else{
                c--;
            }
        }
        return new int[]{-1,-1};
    }
}
public class BinarySearch {

    // cieling is a smallest element in an array which is greater or equals to
    // target number.
    public static int ceilingNum(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        // But what if the target is greater than the greatest number in an array
        if (target > arr[arr.length - 1]) {
            return -1;
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return arr[start];
    }

    // floor is a greatest element in an array which is less than or equals to
    // target number.
    public static int FloorNum(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        // But what if the target is greater than the greatest number in an array
        if (target > arr[arr.length - 1]) {
            return -1;
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return arr[end];
    }

    public static int smallestLetter(char[] arr, char target) {
        int start = 0, end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            }

            else if (target > arr[mid]) {
                start = mid + 1;
            }
        }
        return arr[start] % arr.length;
    }

    public static int[] positions(int[] arr, int target) {

        int[] result = { -1, -1 };

        int startValue = search(arr, target, true);
        int endValue = search(arr, target, false);

        result[0] = startValue;
        result[1] = endValue;

        return result;
    }

    // This method just returns the index value of target
    public static int search(int[] arr, int target, boolean findStartIndex) {
        int result = -1;

        int start = 0, end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target > mid) {
                start = mid + 1;
            }

            else if (target < mid) {
                end = mid - 1;
            }

            else {
                result = mid;
                if (findStartIndex) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return result;
    }

    public static int infiniteSearch(int[] arr, int target) {
        int start = 0, end = 1;

        while (target > arr[end]) {
            int newStart = end+1;
            end =end +(end-start+1)*2;
            start=newStart;
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target > arr[mid]) {
                start = mid + 1;
            }

            else if (target < arr[mid]) {
                end = mid - 1;
            } else {
                return mid;
            }
        }

        return -1;
    }

    public static int binarySearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        // Finding wheather the array is sorted in ascending or descending
        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target == arr[mid]) {
                return mid;
            }

            if (isAsc) {
                if (target > arr[mid]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }

            else {
                if (target > arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }

        }
        return -1;
    }

    public static int rotatedArray(int[] arr, int target){
        int start=0, end=arr.length-1;

        while(start<end){
            int mid=start+(end-start)/2;

            if(mid < end && arr[mid]>arr[mid+1]){
                return mid;
            }
            if(mid > start && arr[mid]<arr[mid-1]){
                return mid;
            }
            if(arr[mid]<=arr[start]){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {3,5,7,9,10,90,100,130,140,160,170};
        int target = 10;
        int result = infiniteSearch(arr, target);
        System.out.println(result);
    }
}

/*
 * Binary Search.
 * Why Binary Search ?
 * 1) Watch kunal Kushwaha binary search video from timestamp 20:00 to 30:00.
 * 2) Time Complexity is log N.
 * 3) If we gave any array containing of 1 million elements then linear seach
 * makes 1 million comparisions to find the element
 * but binary search takes only 20 comparisions to find the element.
 * As the Size increases the time remains constant for Best case scenario
 * Take the Middle element of an array.
 * Check the target element.
 * If (target > middle element) => search in the right side of middle element,
 * If (target < middle element) => search in the left side of middle element.
 * If (target element == middle element) => Then the answer is middle element.
 * If start Index becomes > end Index Then element not found.
 */