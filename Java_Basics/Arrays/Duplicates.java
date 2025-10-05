package Arrays;

import java.util.ArrayList;

public class Duplicates {
    ArrayList<Integer> betterApproach(int[] arr){
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=0;i<arr.length-1;i++){
            int j =i+1;
            if(arr[i]!=arr[j]){
                res.add(arr[i]);
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr={1,1,2,2,3,3,4,5,5};
        Duplicates s1=new Duplicates();
        ArrayList<Integer> res=s1.betterApproach(arr);
        System.out.println(res);
    }
}
