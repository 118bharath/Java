// package Arrays;

// import java.util.ArrayList;
// import java.util.Set;
// import java.util.HashSet;

// public class Duplicates {

//     //TIme complexity is O(N log N) space COmplexity is O(set);
//     public Set<Integer> bruteForce(int[] arr){
//         Set<Integer> nums=new HashSet<>();
//         for(int i=0;i<arr.length;i++){
//             nums.add(arr[i]);
//         }
//         return nums;
//     }

//     //Time Complexity is O(N) adn space Complexity is O(1)
//     int betterApproach(int[] arr){
//         int i=0;
//         for(int j=1;j<arr.length;i++){
//             if(arr[j]!=arr[i]){
//                 arr[i+1]=arr[j];
//                 i++;
//             }
//         }
//         return i+1;
//     }

//     public static void main(String[] args) {
//         int[] arr={1,1,2,2,3,3,4,5,5};
//         Duplicates s1=new Duplicates();
//         ArrayList<Integer> res=s1.betterApproach(arr);
//         System.out.println(res);
//     }
// }
