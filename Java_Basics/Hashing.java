import java.util.HashMap;
import java.util.Scanner;

class Hashmapping{
    Scanner sc=new Scanner(System.in);
    Hashmapping() {
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> mp = new HashMap<>();
        for (int j = 0; j < n; j++) {
            int key = arr[j];
            int freq = 0;
            if (mp.containsKey(key)) freq = mp.get(key);
            freq++;
            mp.put(key, freq);
        }

        int q = sc.nextInt();
        while (q-- > 0) {
            int number = sc.nextInt();
            if (mp.containsKey(number)) System.out.println(mp.get(number));
            else System.out.println(0);
        }
    }
}


public class Hashing {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number of Elements :");
        int N=sc.nextInt();

        int[] arr=new int[N];
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }

        int[] hash=new int[13];
        for(int i=0;i<N;i++){
            hash[arr[i]]+=1;
        }

        System.out.println("Enter the Number of queries :");
        int q=sc.nextInt();
        while (q--!=0) {
            int number=sc.nextInt();
            System.out.println(hash[number]);
        }
        sc.close();
    }
}
