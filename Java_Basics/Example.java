/*
class InsufficientBalanceException extends RuntimeException{
    InsufficientBalanceException(String msg){
        super(msg);
    }
}
class Example{
    void sendMoney(int amt){
        int cb=500;
        if(amt<=cb){
            System.out.println("Send money to your friend");
        }
        else{
            throw new InsufficientBalanceException("Check your balance");
        }
    }
    public static void main(String[] args) { 
        Example t1=new Example();
        t1.sendMoney(5000);
    }
}
*/

import java.util.ArrayList;

class Example{
    static int[] plusOne(int[] arr){
        for(int i=arr.length-1;i>=0;i--){
            arr[i]++;
            if(arr[i]<10){
                return arr;
            }
            arr[i]=0;
        }
        int[] newNumber=new int[arr.length+1];
        newNumber[0]=1;
        return newNumber;
    }
    public static void main(String[] args) {
        
    }
}