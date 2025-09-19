package JavaProblems;

public class Swap {
    static void swap(int[] arr,int index_01, int index_02){
        int temp=arr[index_01];
        arr[index_01]=arr[index_02];
        arr[index_02]=temp;
    }

    static int Max(int[] arr){
      int max=arr[0];
      for(int i=0;i<arr.length;i++){
        if(arr[i]>max){
            max=arr[i];
        }
      }
      return max;
    }

    static void reverse(int[] arr){
        int i = 0, j = arr.length - 1;
        while (i < j) {
            swap(arr, i, j);
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,5,18,4};
        swap(arr,1,3);

        reverse(arr);
        System.out.println(java.util.Arrays.toString(arr)); 
        System.out.println(Max(arr));
    }
}
