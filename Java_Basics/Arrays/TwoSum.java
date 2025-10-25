package Arrays;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    
    //Time Complexity is O(n^2);
    int[] bruteForce(int[] arr, int target){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    return new int[]{i,j};
                }
            }
        }
        return null;
    }

    // Time Complexity is O(N log N) and space complexity is O(N);
    int[] betterSolution(int[] arr, int target){
        HashMap<Integer, Integer> mp=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int key=target-arr[i];
            if(mp.containsKey(key)){
                return new int[]{mp.get(key), i};
            }
            mp.put(arr[i], i);
        }
        return new int[]{-1};
    }

    // If interviewer ask to solve it without using hashing
    // Time complexity is O(N) and O(1);
    int[] optimalApproach(int[] arr, int target){
        int start=0, end=arr.length-1; 
        Arrays.sort(arr);
        while(start<end){
            int sum=arr[start]+arr[end];
            if(sum==target){
                return new int[]{start,end};
            }
            if(sum<target){
                start++;
            }
            if(sum>target){
                end--;
            }
        }
        return new int[]{-1};
    }


    public static void main(String[] args) {
        int[] arr={2,6,5,8,11};
        int target=14;
        TwoSum s1=new TwoSum();
        int[] res=s1.optimalApproach(arr, target);
        System.out.println(Arrays.toString(res));
    }
}
