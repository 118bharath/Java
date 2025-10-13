package Arrays;

import java.util.HashMap;
import java.util.Map;

class LongestSubArray{
    int bruteForce(int[] arr,int k){
        int len=0;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
                if(sum==k){
                    len=Math.max(len, j-i+1);
                }
            }
        }
        return len;
    }

    int betterSolution(int[] arr,int k){
        int n=arr.length;
        Map<Long,Integer> preSumMap=new HashMap<>();
        long sum=0;
        int maxLen=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];

            if(sum==k){
                maxLen=Math.max(maxLen, i+1);
            }

            long rem=sum-k;

            if(preSumMap.containsKey(rem)){
                int len=i-preSumMap.get(rem);
                maxLen=Math.max(maxLen,len);
            }

            if(!preSumMap.containsKey(sum)){
                preSumMap.put(sum,i);
            }
        }
        return maxLen;
    }
}

public class SubArrays {
    public static void main(String[] args) {
        int[] arr={1,2,3,1,1,1,4,3,2};
        LongestSubArray s1=new LongestSubArray();
        int result=s1.betterSolution(arr, 3);
        System.out.println(result);
    }
}
