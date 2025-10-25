package Arrays;

import java.util.Arrays;
import java.util.ArrayList;

public class RearrangeArray {
    
    int[] bruteForce(int[] arr){
        ArrayList<Integer> pos=new ArrayList<>();
        ArrayList<Integer> neg=new ArrayList<>();

        for(int i=0;i<arr.length-1;i++){{
            if(arr[i]>0){
                pos.add(arr[i]);
            }
            else{
                neg.add(arr[i]);
            }
        }}

        for(int i=0;i<(arr.length)/2;i++){
            arr[2*i]=pos.get(i);
            arr[2*i+1]=neg.get(i);
        }
        return arr;
    }

    int[] betterSolution(int[] arr){
        // ArrayList<Integer> res=new ArrayList<>();
        int posIndex=0, negIndex=1;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]<0){
                arr[negIndex]=arr[i];
                negIndex+=2;
            }
            else{
                arr[posIndex]=arr[i];
                posIndex+=2;
            }
        }
        return arr;
    }

    int[] optimalApproach(int[] arr){
        ArrayList<Integer> pos=new ArrayList<>();
        ArrayList<Integer> neg=new ArrayList<>();

        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                pos.add(arr[i]);
            }
            else{
                neg.add(arr[i]);
            }
        }

        if(pos.size()<neg.size()){
            for(int i=0;i<pos.size();i++){
                arr[2*i]=pos.get(i);
                arr[2*i+1]=neg.get(i);
            }

            int index=pos.size()*2;
            for(int i=pos.size();i<neg.size();i++){
                arr[index]=neg.get(i);
                index++;
            }
        }
        else{
            for(int i=0;i<neg.size();i++){
                arr[2*i]=pos.get(i);
                arr[2*i+1]=neg.get(i);
            }

            int index=neg.size()*2;
            for(int i=neg.size();i<pos.size();i++){
                arr[index]=pos.get(i);
                index++;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr={1,2,-4,-5};
        RearrangeArray s1=new RearrangeArray();
        int[] result=s1.optimalApproach(arr);
        System.out.println(Arrays.toString(result));
    }
}
