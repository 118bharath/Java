package Arrays;
// passing function to change element in array
public class Arrays {
    static void change(int[] arr){
        arr[0]=7;
    }
    public static void main(String[] args) {
        int[] arr={45,18,11,10};
        System.out.println(java.util.Arrays.toString(arr));
        change(arr);
        System.out.println(java.util.Arrays.toString(arr));
    }
}

/*
Array is an linear data structure that allows us to store multiple values of the same data type. Array is just collection of reference variables
Syntax: datatype[] var_name=new datatype[size];
        int[] num; // declaration fo array. num is getting defined in the stack.
        res=new int[5]; // initialization. Here the object is being created in the memory (heap).
        Here new keyword is used to create an object in heap memory
    int[] arr => This is executed in compile time.
    new int[5]; => This is creating the object in heap memory. This happens at runtime(Dynamic Memory Allocation).
Array objects are stored in heap.
Heap objects are not continuous memory allocation.
Hence, Array memory storage may not be continous. It is dependent on JVM.

Here an important should come 

There are three ways to print the elements in array
1. for loop
2. enhanced for loop
3. using .toString method
    Ex: int[] arr=new int[5];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }

        System.out.println(java.util.Arrays.toString(arr));
        sc.close();
 */