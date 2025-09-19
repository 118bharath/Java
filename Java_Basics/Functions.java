public class Functions {    
    int a = 20 ; 
    static void mind(int a) {
        System.out.println(a + "x"); 
        a = 30;
        System.out.println(a + "x");
    }
    public static void main(String[] args) {
        mind(20);
    }
}

/*
Block Scope , Loop scope , Method/Function Scope variable 

In java , for arguments the value are passed by only value for primitive data types 
It means the arguments in functions will only refer to the primitive datatypes , when changes occur they remain to function level and does not reflect in main code.
    Ex: int a = 20 ; 
    static void mind(int a) {
        System.out.println(a + "x"); 
        a = 30;
        System.out.println(a + "x");
    }
     mind(a) ;
     System.out.println(a +" after mind function"); output is 20 
    Here we tried to change the value of a in the funtion but the value of a doesn't change 

    Shadowing in Java occurs when a variable declared in an inner scope has the same name as a variable declared in an outer scope. 
This inner variable "shadows" or hides the outer variable, making the outer variable temporarily inaccessible within that inner scope.


For datatypes like Array , they are passed by value reference , so when array is passed as arguement to functional block 
The changes made in functional block are reflected everywhere ... 
Method Overloading : Functions with same names can exist they have different type of vairbales or arguements 

Example 
lap(45);
static void lap (int x ){
    System.out.println(x);
}

static void lap(String y) {
    System.out.println(y);
}
*/
