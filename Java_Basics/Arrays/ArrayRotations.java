package Arrays;
import java.util.Arrays;

class RightRotation{

    public void reverse(int[] arr,int start,int end){
        while (start<end) {
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;   
        }
    }

    public int[] bruteForce(int[] arr, int d){
        d=d%arr.length;
        int[] temp=new int[arr.length];
        
        for(int i=0;i<arr.length;i++){
            int newIndex=(i+d)%arr.length;
            temp[newIndex]=arr[i];
        }

        System.arraycopy(temp,0,arr,0,arr.length);
        return arr;
    }

    public int[] optimalSolution(int[] arr,int d){
        int n=arr.length;
        d=d%n;

        reverse(arr, 0, n-1);
        reverse(arr, 0, d-1);
        reverse(arr, d, n-1);
        return arr;
    }
}

class KArrayRotations{

    public void reverse(int[] arr,int start,int end){
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }

    // Time complexity is O(n+d) and extra space is O(d);
    public int[] bruteForce(int[] arr, int d){
        d=d%arr.length;
        int[] temp=new int[d];
        System.arraycopy(arr,0,temp,0,d);  // This step is taking O(d) time because we are looping through d elements

        for(int i=d;i<arr.length;i++){  // This step is taking O(n-d) time to shift the elements from one index to another
            arr[i-d]=arr[i];
        }
        // int j=0; intead of taking j
        for(int i=arr.length-d;i<arr.length;i++){  // This step is taking O(d) because we are putting back d elemtns
            arr[i]=temp[i-(arr.length-d)];
                // temp[4-(7-3)] => temp[4-4] => temp[0];
                // temp[5-(7-3)] => temp[5-4] => temp[1];
                // temp[6-(7-3)] => temp[6-4] => temp[2];
            // j++;
        }
        return arr;
    }

    public int[] optimalSolution(int[] arr,int d){
       d=d%arr.length;

       reverse(arr,0,d-1);
       reverse(arr,d,arr.length-1);
       reverse(arr,0,arr.length-1);
       return arr;
    }
}

public class ArrayRotations {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};
        RightRotation a1=new RightRotation();
        int[] ans=a1.optimalSolution(arr, 3);
        // KArrayRotations k1=new KArrayRotations();
        // int[] res=k1.optimalSolution(arr, 3);
        System.out.println(Arrays.toString(ans));
        System.out.println(Short.MIN_VALUE);
        System.out.println(Short.MAX_VALUE);
        // System.out.println(Arrays.toString(res));
    }
}
