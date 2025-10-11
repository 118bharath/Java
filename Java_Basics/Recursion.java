// import java.util.Arrays;

class Problems{

    void names(int i,int N){
        if(i>N){
            return;
        }
        System.out.println("Bharath");
        names(i+1,N);
    }

    void numbers(int i,int N){
        if(i>N){
            return;
        }
        System.out.println(i);
        numbers(i+1,N);
    }

    void numbersReverse(int i,int N){
        if(i>N){
            return;
        }
        System.out.println(N-i);
        numbersReverse(i+1,N);
    }

    int sumOfNumbers(int sum, int i, int N){
        if(i>N){
            return sum;
        }
        sum+=i;
        return sumOfNumbers(sum,i+1, N);
    }

    int factorial(int N){
        if(N==0){
            return 1;
        }
        return N * factorial(N-1);
    }

    int[] reverseArray(int i, int[] arr){
        /* We solved this using two pointer l and r. So if someone ask to solve it using one pointer there is another solution
        if(l>=r){
            return arr;
        }
        int temp=arr[l];
        arr[l]=arr[r];
        arr[r]=temp;
        return reverseArray(l+1, r-1, arr);
         */

        if(i>(arr.length-1)/2){  
            return arr;
        }
        int temp=arr[i];
        arr[i]=arr[arr.length-i-1];
        arr[arr.length-i-1]=temp;
        return reverseArray(i+1, arr);

    }

    Boolean palindrome(int i, String str){
        if(i>=str.length()/2){
            return true;
        }
        if(str.charAt(i)!=str.charAt(str.length()-i-1)){
            return false;
        }
        return palindrome(i+1, str);
    }

    //Time complexity is near to (exponential in nature) O(2^n).
    int fibonacci(int N){
        if(N<=1){
            return N;
        }
        return fibonacci(N-1) + fibonacci(N-2);
    }
}

class Recursion{
    void function(int i,int N){
        if(i>N){
            return;
        }
        System.out.println(i);
        function(i+1,N);
    }
    public static void main(String[] args) {
        // int[] arr={1,2,3,4,5,6,7,8,9};
        // String name="bharath"; 
        Problems s1=new Problems();
        int result=s1.fibonacci(5);
        System.out.println(result);
  }
}