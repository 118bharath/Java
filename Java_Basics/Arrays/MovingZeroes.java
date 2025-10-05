package Arrays;

import java.util.Arrays;
import java.util.ArrayList;

public class MovingZeroes {

    int[] bruteForce(int[] arr){
        ArrayList<Integer> temp=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if (arr[i]!=0){
                temp.add(arr[i]);
            }
        }

        for(int i=0;i<temp.size();i++){
            arr[i]=temp.get(i);
        }

        for(int i=temp.size();i<arr.length;i++){
            arr[i]=0;
        }
        return arr;
    }

    int[] optimalSolution(int[] arr){
        int j=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                j=i;
                break;
            }
        }

        for(int i=j+1;i<arr.length;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }

        return arr;
    }

    public static void main(String[] args) {
        int[] arr={1,4,2,0,4,7,0,4,9,0,6,0,7,9,0};
        MovingZeroes s1=new MovingZeroes();
        int[] result=s1.optimalSolution(arr);
        System.out.println(Arrays.toString(result));
    }
}
