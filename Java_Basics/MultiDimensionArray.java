import java.util.Scanner;
import java.util.ArrayList;

class MultiDimensionArrayList{
    private Scanner in = new Scanner(System.in);
    ArrayList<ArrayList<Integer>> list = new ArrayList<>();

    // initialize and read a 3x3 matrix from input
    public MultiDimensionArrayList() {
        for (int i = 0; i < 3; i++) {
            list.add(new ArrayList<>());
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                list.get(i).add(in.nextInt());
            }
        }
    }

    public ArrayList<ArrayList<Integer>> getList() {
        return list;
    }
}

class ArrayListExample{
    ArrayList<Integer> list=new ArrayList<>(10);
    public ArrayListExample() {
        list.add(67);
        list.add(45);
        list.add(69);
        list.add(23);
        list.add(14);
        list.add(3);
        list.add(7);
        list.add(8);

        System.out.println(list);
    }
}

public class MultiDimensionArray extends ArrayListExample{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] arr=new int[3][3];
        //Taking input of a 2D array
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                arr[row][col]=sc.nextInt();
            }
        }
        for(int[] a:arr){
            System.out.println(java.util.Arrays.toString(a));
        }

        ArrayListExample list=new ArrayListExample();
        System.out.println(list.list);
        sc.close();
    }
}


/*
2D Arrays(MultiDimensional Arrays)

The syntax to declare multidimensional array is
    1. int[][] arr=new int[3][];
    Here mentioning columns is not mandatory int[3][3];
    2. int[][] arr={
            {1,2,3},
            {2,3,4},
            {4,5,6}
        };
    To print the arrays as output we should use Arrays.deepToString(arr) method.

Method 1: way to output a 2D array
    for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                System.out.print(arr[row][col]+ " ");
            }
            System.out.println();
    }
Method 2: way to output a 2D array
    for(int row=0;row<arr.length;row++){
            System.out.println(java.util.Arrays.toString(arr[row]));
        }
Method 3: way to output a 2D array
    for(int[] a:arr){
            System.out.println(java.util.Arrays.toString(a));
    }
ArrayList

If you don't want to mention the array length or don't know what will be my array length you can declare array by using ArrayList.
Internally (In memory) size is actually fixed. When arrayList fill up by some amount (Ex: 50%) It will create a new arrayList of size ( double the size of previous list ).
Then it will copy the elements of previous arrayList to new Arraylist and previous arrayList is deleted.
Syntax: ArrayList<Integer> list = new ArrayList<Integer>();
In ArrayList you cannot pass primitives you are only allowed to pass Wrapper classes.

If you want to access any element in ArrayList you should use 
   referenceVariable.method() and not referenceVariable[index]

 */