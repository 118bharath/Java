package Arrays;

public class MissingNumber {

    //Time complexity is O(N*N) ans space complexity is O(1);
    int bruteForce(int[] arr){
        for(int i=1;i<arr.length;i++){
            int flag=0;
            for(int j=0;j<arr.length-1;j++){
                if(arr[j]==i){
                    flag=1;
                    break;
                }
            }
            if(flag==0){
                return i;
            }
        }
        return -1;
    }

    //time complexity is O(N)
    int betterSolution(int[] arr){
        int N=arr.length;
        int[] hash=new int[N+1];
        for(int i=0;i<N-1;i++){ //O(N)
            hash[arr[i]]+=1;
        }

        for(int i=0;i<N;i++){ //O(N)
            if(hash[i]==0){
                return i;
            }
        }
        return -1;
    }

    int optimalSolution(int[] arr){
        int xor1=0;
        int xor2=0;
        int N=arr.length-1;
        for(int i=0;i<N;i++){
            xor2=xor2^arr[i];
            xor1=xor1^(i+1);
        }
        return xor1^xor2;
    }
     
    int consecutiveNums(int[] arr, int target){
        int max=0;
        int count=0;
        for(int i=0;i<arr.length-1; i++){
            if(arr[i]==target){
                count++;
                max=Math.max(max,count);
            }
            else{
                count=0;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr={1,2,4,5};
        MissingNumber m1=new MissingNumber();
        int res=m1.bruteForce(arr);
        System.out.println(res);
    }
}
