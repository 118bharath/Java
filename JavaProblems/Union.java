package JavaProblems;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Union {
    ArrayList<Integer> bruteForce(int[] arr_01, int[] arr_02){
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<arr_01.length;i++){
            set.add(arr_01[i]);
        }

        for(int i=0;i<arr_02.length;i++){
            set.add(arr_02[i]);
        }

        ArrayList<Integer> union=new ArrayList<>();
        for(int element: set){
            union.add(element);
        }
        return union;
    }

    public static void main(String[] args) {
        int[] arr_01={1,1,2,3,4,5};
        int[] arr_02={2,3,4,4,5,6};
        Union s1=new Union();
        ArrayList<Integer> result=s1.bruteForce(arr_01, arr_02);
        System.out.println(result);
    }
}
