package Arrays;

import java.util.HashMap;

public class LeastRepeatedNum {
    
    // Time complexity is O(n^2);
    int bruteForce(int[] arr){
        int count=0;
        for(int i=0;i<arr.length-1;i++){
            int num=arr[i];
            for(int j=0;j<arr.length-1;j++){
                if(arr[j]==num){
                    count++;
                }
            }
            if (count==1){
                return num;
            }
        }
        return -1;
    }

    //Time COmplexity is O(3N) and space complexity is O(max) (depends on input);
    int betterSolution(int[] arr){
        int max=arr[0];
        for(int i=0;i<arr.length-1;i++){
            max=Math.max(max,arr[i]);
        }
        int[] hash=new int[max];
        for(int i=0;i<arr.length-1;i++){
            hash[arr[i]]+=1;
        }
        for(int i=0;i<arr.length-1;i++){
            if(hash[arr[i]]==1){
                return arr[i];
            }
        }
        return -1;
    }

    // The above solutions cannot handle negative values and large data so in order to overcome the problem we use map data structure
    long betterSolution_02 (int[] arr){
        HashMap<Long, Integer> mp=new HashMap<>();
        for(int i=0;i<arr.length-1;i++){
            long key=arr[i];
            int freq=0;
            if(mp.containsKey(key)){
                freq++;
                mp.put(key, freq);
            }
        }
        for(long i=0;i<arr.length-1;i++){
            if(mp.containsKey(arr[i])){
                return (long) arr[i];
            }
        }
    }
}
