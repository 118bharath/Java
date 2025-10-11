import java.util.HashMap;
import java.util.Scanner;

class Example{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        HashMap<Integer, Integer> mp=new HashMap<>();
        for(int j=0;j<n;j++){
            int key=arr[j];
            int freq=0;
            if(mp.containsKey(key)) freq = mp.get(key);
            freq++;
            mp.put(key,freq);
        }

        for(int key:arr){
            if(mp.containsKey(key)) System.out.println(mp.get(key));
        }

        // int q=sc.nextInt();
        // while(q-- > 0){
        //     int number=sc.nextInt();
        //     if(mp.containsKey(number)) System.out.println(mp.get(number));
        //     else System.out.println(0);
        // }
        sc.close();
    }   
}
