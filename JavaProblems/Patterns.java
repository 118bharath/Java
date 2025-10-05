package JavaProblems;

class SquarePattern{
    void display(int n){
        for(int i=0;i<=n;i++){
            for(int j=0;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

class RightTrianglePattern{
    void display(int n){
        for (int i=0;i<=n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

class ReverseRightTrianglePattern{
    void display(int n){
        for (int i=1;i<=n;i++){
            for(int j=0;j<n-i+1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

class TrianglePattern{
    void triangle(int n){
        for(int i=0; i<n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*i+1;j++){
                System.out.print("*");
            }
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    void reverseTriangle(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*n-(2*i+1);j++){
                System.out.print("*");
            }
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

class Pattern_9{
    void display(int n){
        TrianglePattern t1=new TrianglePattern();
        t1.triangle(5);
        t1.reverseTriangle(5);
    }
}


public class Patterns {
    public static void main(String[] args) {
        Pattern_9 s1=new Pattern_9();
        s1.display(5);
    }
}
