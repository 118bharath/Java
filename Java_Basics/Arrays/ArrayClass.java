package Arrays;
import java.util.Arrays;

class ArrayClass{
    public static void main(String[] args) {
        int[][] arr_01={{10,20,30,40,50,60}};
        int[][] arr_02={{10,20,30,40,50,60}};

        // System.out.println("Integer Array : " + Arrays.toString(arr_01));

        System.out.println(Arrays.equals(arr_01,arr_02));
    }
}