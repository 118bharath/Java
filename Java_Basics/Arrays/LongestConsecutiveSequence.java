package Arrays;

/*
 * Longest Consecutive Sequence means if a array contains elements [102,4,100,1,101,3,2,1,1] then the sequence will be 
 * [1,2,3,4] or [100,101,102] the maximum length of resulted sequence will be the answer.
 * 
 */

public class LongestConsecutiveSequence {
    boolean linearSearch(int[] arr, int num){
        for(int i=0;i<arr.length;){
            if(arr[i]==num){
                return true;
            }
            return false;
        }
        return false;
    }

    // Time Complexity is O(n*N) and space is O(1)
    int bruteForce(int[] arr){
        int longest=1;
        for(int i=0;i<arr.length;i++){
            int x=arr[i];
            int count=1;
            while (linearSearch(arr, x+1)==true) {
                x=x+1;
                count=count+1;
                longest=Math.max(count, longest);
            }
        }
        return longest;
    }
}
