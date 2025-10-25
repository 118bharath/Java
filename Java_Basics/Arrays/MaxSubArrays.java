package Arrays;


public class MaxSubArrays {
    
    //Time Complexity is O(N^2) and Space Complexity is O(1);
    int bruteForce(int[] arr){
        int max=0;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
                max=Math.max(sum,max);
            }
        }
        return max;
    }

    //Time Complexity is O(N) and space complexity is O(1);
    int optimalApproach(int[] arr){
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum<0){
                sum=0;
            }
            max=Math.max(sum,max);
        }
        return max>0? max : 0;
    }

    // Sometimes interviewer may ask to return the subarrays with maxsubarray so in order to return that we need to make slight changes in optimalApprach
    int maxSubArrays(int[] arr){
        int max=Integer.MIN_VALUE, sum=0;
        int start=0, end=0, tempStart=0;
        for(int i=0;i<arr.length;i++){
            if(sum==0){
                tempStart=i;
            }
            sum+=arr[i];
            if(sum>max){
                max=sum;
                start=tempStart;
                end=i;
            }
            if(sum<0){
                sum=0;
            }
        }
        System.out.println("start=" + start + ", end=" + end);
        return max;
    }

    public static void main(String[] args) {
        int[] arr={-2,-3,4,-1,-2,1,5,-3};
        MaxSubArrays s2=new MaxSubArrays();
        int result=s2.optimalApproach(arr);
        System.out.println(result);
    }
}
