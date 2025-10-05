package Algorithms;
import java.util.Arrays;

class Problems{
    public static boolean searchInStrings(String str,char target){
        if(str.length()==0){
            return false;
        }
        /*
        for(int i=0;i<str.length();i++){
            if(target==str.charAt(i)){
                return true;
            }
        }
         */
        for(char ch:str.toCharArray()){
            if(ch==target){
                return true;
            }
        }
        return false;
    }

    public static int minNum(int[] arr){
        int smallNum=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<smallNum){
                smallNum=arr[i];
            }
        }
        return smallNum;
    }

    public static int[] search_2d(int[][] arr, int target){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(target==arr[i][j]){
                    return new int[]{i,j}; 
                }
            }
        }
        return new int[]{-1,-1};
    }

    public static int evenNums(int[] arr){
        int count=0;
        for (int num : arr) {
            if((even(num))%2==0){
                count++;
            }
        }
        return count;
    }

    //count number of digits in mumber
    public static int even(int num) {

        if (num<0){
            num=num*-1;
        }

        //Optimized Method for finding if the number have even number of digits is
        return (int)(Math.log10(num))+1;

        /* Brute FOrce Method
        int count=0;
        if (num<0){
            num=num*-1;
        }

        if(num==0){
            return 1;
        }

        while(num>0){
            count++;
            num=num/10;
        }

        return count;
         */
    }

    public static int[] RichestPerson(int[][] arr){
        int max=Integer.MIN_VALUE;
        int index=-1;
        for(int i=0;i<arr.length;i++){
            int rowSum=0;
            for(int j=0;j<arr[i].length;j++){
                rowSum+=arr[i][j];
            }
            if(rowSum>max){
                max=rowSum;
                index=i;
            }
        }
        return new int[] {max,index};
    }
}


public class LinearSearch {
    //search in the array: return the index if item found or else return -1 if not found
    static int linearSearch(int[] arr, int target){
        if(arr.length==0){
            return -1;
        }

        //run for loop
        for(int i=0;i<arr.length;i++){
            //check for element at every index if it is = target
            int element =arr[i];
            if(element==target){
                return i;
            }
        }
        //this line will execute if none of the return value is found hence the target not found
        return Integer.MAX_VALUE;
    }

    public static void main(String[] args) {

        int[][] arr_2d={
            {10,39,54,76},
            {34,6,23,57,93,2,3},
            {23,67,78,5,90,44},
            {24,45,18}
        };

        
        int[] arr={34,65,66,-55,7,1,3,5,2,4,45};
        int target=45;

        int res=linearSearch(arr,target);
        System.out.println(res);

        int[] ans_2d=Problems.search_2d(arr_2d, target);
        System.out.println(Arrays.toString(ans_2d));

        int ans=Problems.minNum(arr);
        System.out.println(ans);

        int ans_even=Problems.evenNums(arr);
        System.out.println(ans_even);

        int[] ans_rich=Problems.RichestPerson(arr_2d);
        System.out.println(ans_rich[0]+ " " + ans_rich[1]);
    }
}
