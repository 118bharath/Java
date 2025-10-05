class Solution{
    public int numWaterBottles(int numBottles,int numExchange){
        int ans=0;
        int res=numBottles/numExchange;
        if(res==1){
            return numBottles+1;
        }
        else{
            while (res>1) {
                ans=numBottles+res;
                res=numBottles/numExchange;
            }
        }
        return ans;
    }
}

public class Example {
    public static void main(String[] args) {
        int numBottles=9;
        int numExchange=3;
        Solution s1=new Solution();
        int result=s1.numWaterBottles(numBottles, numExchange);
        System.out.println(result);
        System.out.println(Integer.SIZE);
    }
}