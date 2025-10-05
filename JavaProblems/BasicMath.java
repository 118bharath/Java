package JavaProblems;
import java.util.ArrayList;
import java.util.Collections;

class CountNum{
    public static int countNum(int num){
        int count=0;
        while (num>0) {
            int mod=num%10;
            count=count+1;
            num=num/10;
        }
        return count;
    }
}

class ReverseNum{
    public static int reverseNum(int num){
        int res=0;
        while(num>0){
            int mod=num%10;
            res=res*10+mod;
            num=num/10;
        }
        return res;
    }
}

class Palindrome{
    public static Boolean palindrome(int num){
        int res=0;
        int dup=num;
        while(num>0){
            int mod=num%10;
            res=res*10+mod;
            num=num/10;
        }
        if(dup==res){
            return true;
        }
        return false;
        
    }
}

class ArmstrongNum{
    public static Boolean armstrongNum(int num){
        int sum=0;
        int dup=num;
        int n=0;
        while(dup!=0){
            dup/=10;
            ++n;
        }
        
        dup=num;

        while(num>0){
            int mod=num%10;
            sum+=Math.pow(mod,n);
            num/=10;
        }
        return dup==sum;
        
    }
}

class Divisons{
    // Time Complexity is O(sqrt N)
    public static ArrayList<Integer> divisons(int n){
        int sqrt=(int) Math.sqrt(n);
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i=1;i<=sqrt;i++){
            if(n%i==0){
                arr.add(i);
                if(n/i!=i){
                    arr.add(n/i);
                }
            }
        }
        Collections.sort(arr);
        return arr;
    }
}

class GCD{
    // Watch strivers video basic maths for dsa from 44:00 till last.
    public static int gcd(int a, int b){
        int gcd=0;
        while(a>0 && b>0){
            if(a>b){
                a=a%b;
            }
            else{
                b=b%a;
            }
            if(a==0){
                gcd=b;
            }
            else{
                gcd=a;
            }
        }
        return gcd;
    }
} 

public class BasicMath {
    public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);
        // int num=sc.nextInt();
        // ArrayList<Integer> res=Divisons.divisons(num);
        int res=GCD.gcd(52,10);
        System.out.println(res);
        // sc.close();
    }
}
