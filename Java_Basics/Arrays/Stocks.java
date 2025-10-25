package Arrays;

class Stocks{
    
    //Time Complexity isO(N) and space Complexity is O(1);
    int bestTime(int[] arr){
        int min=arr[0], profit=0;
        for(int i=1;i<arr.length;i++){
            int cost=arr[i]-min;
            profit=Math.max(profit,cost);
            min=Math.min(min, arr[i]);
        }
        return profit;
    }

    public static void main(String[] args) {
        int[] arr={7,1,5,3,6,4};
        Stocks s1=new Stocks();
        int result=s1.bestTime(arr);
        System.out.println(result);
    }
}