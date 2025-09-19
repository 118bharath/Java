import java.util.Scanner;

public class JaggedArray{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int subArrays=sc.nextInt();
        int arr[][]=new int[subArrays][];

        for(int i=0; i<arr.length;i++){
            int sizeOfSubArray=sc.nextInt();
            arr[i]=new int[sizeOfSubArray];
        }
        // int arr[][] = new int[2][];
        // arr[0]=new int[3];
        // arr[1]=new int[2];
        // int r=5;
        // int arr[][]=new int[r][];

        // for(int i=0;i<arr.length;i++){
        //     arr[i]=new int[i+1];
        // }



        int count=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                arr[i][j]=count++;
            }
        }

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}